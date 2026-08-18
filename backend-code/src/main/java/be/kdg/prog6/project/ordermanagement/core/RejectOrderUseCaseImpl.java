package be.kdg.prog6.project.ordermanagement.core;

import be.kdg.prog6.project.ordermanagement.domain.Order;
import be.kdg.prog6.project.ordermanagement.domain.OrderId;
import be.kdg.prog6.project.ordermanagement.domain.exceptions.OrderNotFoundException;
import be.kdg.prog6.project.ordermanagement.port.in.command.RejectOrderCommand;
import be.kdg.prog6.project.ordermanagement.port.in.usecases.RejectOrderUseCase;
import be.kdg.prog6.project.ordermanagement.port.out.LoadOrderPort;
import be.kdg.prog6.project.ordermanagement.port.out.SaveOrderPort;
import be.kdg.prog6.project.restaurantmanagement.domain.RestaurantId;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class RejectOrderUseCaseImpl implements RejectOrderUseCase {

    private final LoadOrderPort loadOrderPort;
    private final List<SaveOrderPort> saveOrderPorts;

    public RejectOrderUseCaseImpl(LoadOrderPort loadOrderPort, List<SaveOrderPort> saveOrderPorts) {
        this.loadOrderPort = loadOrderPort;
        this.saveOrderPorts = saveOrderPorts;
    }

    @Override
    @Transactional
    public void rejectOrder(RejectOrderCommand command) {
        RestaurantId restaurantId = new RestaurantId(command.restaurantId());
        OrderId orderId = new OrderId(command.orderId());
        Order order = loadOrderPort.loadOrder(orderId)
                .orElseThrow(() -> new OrderNotFoundException("Order not found: " + command.orderId()));

        if (!order.getRestaurantId().equals(restaurantId)) {
            throw new IllegalArgumentException("Order does not belong to this restaurant");
        }

        order.reject(command.reason());

        saveOrderPorts.forEach(port -> port.saveOrder(order));
    }
}
