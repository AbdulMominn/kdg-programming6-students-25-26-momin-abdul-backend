package be.kdg.prog6.project.ordermanagement.core;

import be.kdg.prog6.project.ordermanagement.domain.Order;
import be.kdg.prog6.project.ordermanagement.domain.OrderId;
import be.kdg.prog6.project.ordermanagement.domain.exceptions.OrderNotFoundException;
import be.kdg.prog6.project.ordermanagement.port.in.command.MarkOrderReadyCommand;
import be.kdg.prog6.project.ordermanagement.port.in.usecases.MarkOrderReadyUseCase;
import be.kdg.prog6.project.ordermanagement.port.out.LoadOrderPort;
import be.kdg.prog6.project.ordermanagement.port.out.SaveOrderPort;
import be.kdg.prog6.project.restaurantmanagement.domain.RestaurantId;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class MarkOrderReadyUseCaseImpl implements MarkOrderReadyUseCase {

    private final LoadOrderPort loadOrderPort;
    private final List<SaveOrderPort> saveOrderPorts;

    public MarkOrderReadyUseCaseImpl(LoadOrderPort loadOrderPort, List<SaveOrderPort> saveOrderPorts) {
        this.loadOrderPort = loadOrderPort;
        this.saveOrderPorts = saveOrderPorts;
    }

    @Override
    @Transactional
    public void markOrderReady(MarkOrderReadyCommand command) {
        OrderId orderId = new OrderId(command.orderId());
        RestaurantId restaurantId = new RestaurantId(command.restaurantId());
        Order order = loadOrderPort.loadOrder(orderId)
                .orElseThrow(() -> new OrderNotFoundException("Order not found: " + orderId));

        if (!order.getRestaurantId().equals(restaurantId)) {
            throw new IllegalArgumentException("Order does not belong to this restaurant");
        }

        order.markReady();

        saveOrderPorts.forEach(port -> port.saveOrder(order));
    }
}