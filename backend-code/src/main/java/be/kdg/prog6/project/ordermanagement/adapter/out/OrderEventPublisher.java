package be.kdg.prog6.project.ordermanagement.adapter.out;

import be.kdg.prog6.project.ordermanagement.domain.Order;
import be.kdg.prog6.project.ordermanagement.port.out.SaveOrderPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;

@Component
public class OrderEventPublisher implements SaveOrderPort {

    private static final Logger logger = LoggerFactory.getLogger(OrderEventPublisher.class);
    private final ApplicationEventPublisher applicationEventPublisher;

    public OrderEventPublisher(ApplicationEventPublisher applicationEventPublisher) {
        this.applicationEventPublisher = applicationEventPublisher;
    }

    @Override
    public Order saveOrder(Order order) {
        order.getDomainEvents().forEach(event -> {
            logger.info("Publishing order event: {} for order {}",
                    event.getClass().getSimpleName(), order.getOrderId());
            applicationEventPublisher.publishEvent(event);
        });
        order.clearDomainEvents();
        return order;
    }
}