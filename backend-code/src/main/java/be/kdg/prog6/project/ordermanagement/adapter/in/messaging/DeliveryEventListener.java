package be.kdg.prog6.project.ordermanagement.adapter.in.messaging;

import be.kdg.prog6.project.common.config.RabbitMQTopology;
import be.kdg.prog6.project.common.events.OrderDeliveredEvent;
import be.kdg.prog6.project.common.events.OrderLocationEvent;
import be.kdg.prog6.project.common.events.OrderPickedUpEvent;
import be.kdg.prog6.project.ordermanagement.domain.Coordinates;
import be.kdg.prog6.project.ordermanagement.domain.Order;
import be.kdg.prog6.project.ordermanagement.domain.OrderId;
import be.kdg.prog6.project.ordermanagement.port.out.LoadOrderPort;
import be.kdg.prog6.project.ordermanagement.port.out.SaveOrderPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;


import java.util.List;

@Component
public class DeliveryEventListener {

    private static final Logger logger = LoggerFactory.getLogger(DeliveryEventListener.class);

    private final LoadOrderPort loadOrderPort;
    private final List<SaveOrderPort> saveOrderPorts;

    public DeliveryEventListener(LoadOrderPort loadOrderPort, List<SaveOrderPort> saveOrderPorts) {
        this.loadOrderPort = loadOrderPort;
        this.saveOrderPorts = saveOrderPorts;
    }

    @RabbitListener(queues = RabbitMQTopology.ORDER_PICKED_UP_QUEUE)
    @Transactional
    public void handleOrderPickedUp(OrderPickedUpEvent event) {
        logger.info("Received OrderPickedUpEvent for order: {}", event.orderId());

        try {
            Order order = loadOrderPort.loadOrder(new OrderId(event.orderId()))
                    .orElseThrow(() -> new IllegalArgumentException("Order not found: " + event.orderId()));

            order.markPickedUp();
            saveOrderPorts.forEach(port -> port.saveOrder(order));

            logger.info("Order {} marked as picked up", event.orderId());
        } catch (Exception e) {
            logger.error("Error processing OrderPickedUpEvent for order {}: {}",
                    event.orderId(), e.getMessage(), e);
            throw e;
        }
    }

    @RabbitListener(queues = RabbitMQTopology.ORDER_DELIVERED_QUEUE)
    @Transactional
    public void handleOrderDelivered(OrderDeliveredEvent event) {
        logger.info("Received OrderDeliveredEvent for order: {}", event.orderId());

        try {
            Order order = loadOrderPort.loadOrder(new OrderId(event.orderId()))
                    .orElseThrow(() -> new IllegalArgumentException("Order not found: " + event.orderId()));

            if (!order.getState().name().equals("PICKED_UP")) {
                logger.warn("Order {} is in state {} but received delivered event. Attempting to mark as picked up first.",
                        event.orderId(), order.getState());

                if (order.getState().name().equals("READY_FOR_PICKUP")) {
                    order.markPickedUp();
                }
            }

            order.markDelivered();
            saveOrderPorts.forEach(port -> port.saveOrder(order));

            logger.info("Order {} marked as delivered", event.orderId());
        } catch (Exception e) {
            logger.error("Error processing OrderDeliveredEvent for order {}: {}",
                    event.orderId(), e.getMessage(), e);
            throw e;
        }
    }

    @RabbitListener(queues = RabbitMQTopology.ORDER_LOCATION_QUEUE)
    @Transactional
    public void handleOrderLocation(OrderLocationEvent event) {
        logger.debug("Received OrderLocationEvent: eventId={}, orderId={}, location={}",
                event.eventId(), event.orderId(), event.location());

        if (event.location() == null) {
            logger.debug("Location data is null for order {}, skipping", event.orderId());
            return;
        }

        logger.info("Updating courier location for order {} to ({}, {})",
                event.orderId(), event.location().lat(), event.location().lng());

        try {
            Order order = loadOrderPort.loadOrder(new OrderId(event.orderId()))
                    .orElseThrow(() -> new IllegalArgumentException("Order not found: " + event.orderId()));

            Coordinates location = new Coordinates(event.location().lat(), event.location().lng());
            order.updateCourierLocation(location);
            saveOrderPorts.forEach(port -> port.saveOrder(order));

            logger.info("Successfully updated courier location for order {}", event.orderId());
        } catch (Exception e) {
            logger.error("Error processing OrderLocationEvent for order {}: {}",
                    event.orderId(), e.getMessage(), e);
        }
    }
}
