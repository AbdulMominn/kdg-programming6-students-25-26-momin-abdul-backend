package be.kdg.prog6.project.ordermanagement.core;

import be.kdg.prog6.project.ordermanagement.domain.Coordinates;
import be.kdg.prog6.project.ordermanagement.domain.Order;
import be.kdg.prog6.project.ordermanagement.domain.OrderId;
import be.kdg.prog6.project.ordermanagement.domain.exceptions.OrderNotFoundException;
import be.kdg.prog6.project.ordermanagement.port.in.command.AcceptOrderCommand;
import be.kdg.prog6.project.ordermanagement.port.in.usecases.AcceptOrderUseCase;
import be.kdg.prog6.project.ordermanagement.port.out.LoadOrderPort;
import be.kdg.prog6.project.ordermanagement.port.out.SaveOrderPort;
import be.kdg.prog6.project.restaurantmanagement.domain.Restaurant;
import be.kdg.prog6.project.restaurantmanagement.domain.RestaurantId;
import be.kdg.prog6.project.restaurantmanagement.port.out.LoadRestaurantPort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AcceptOrderUseCaseImpl implements AcceptOrderUseCase {

    private final LoadOrderPort loadOrderPort;
    private final LoadRestaurantPort loadRestaurantPort;
    private final List<SaveOrderPort> saveOrderPorts;

    public AcceptOrderUseCaseImpl(LoadOrderPort loadOrderPort,
                                  LoadRestaurantPort loadRestaurantPort,
                                  List<SaveOrderPort> saveOrderPorts) {
        this.loadOrderPort = loadOrderPort;
        this.loadRestaurantPort = loadRestaurantPort;
        this.saveOrderPorts = saveOrderPorts;
    }

    @Override
    @Transactional
    public void acceptOrder(AcceptOrderCommand command) {
        RestaurantId restaurantId = new RestaurantId(command.restaurantId());
        OrderId orderId = new OrderId(command.orderId());
        Order order = loadOrderPort.loadOrder(orderId)
                .orElseThrow(() -> new OrderNotFoundException("Order not found: " + orderId));

        if (!order.getRestaurantId().equals(restaurantId)) {
            System.out.println(command.restaurantId() + " === " +  order.getRestaurantId());
            throw new IllegalArgumentException("Order does not belong to this restaurant");
        }

        Restaurant restaurant = loadRestaurantPort.loadByRestaurantId(new RestaurantId(command.restaurantId()))
                .orElseThrow(() -> new IllegalArgumentException("Restaurant not found: " + restaurantId));

        Coordinates restaurantCoords = restaurant.getAddress().toCoordinates();
        order.accept(restaurantCoords);

        saveOrderPorts.forEach(port -> port.saveOrder(order));
    }
}
