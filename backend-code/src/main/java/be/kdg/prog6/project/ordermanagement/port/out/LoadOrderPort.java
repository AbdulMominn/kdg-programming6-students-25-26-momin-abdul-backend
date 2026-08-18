package be.kdg.prog6.project.ordermanagement.port.out;

import be.kdg.prog6.project.ordermanagement.domain.Order;
import be.kdg.prog6.project.ordermanagement.domain.OrderId;
import be.kdg.prog6.project.ordermanagement.domain.valueobjects.OrderState;
import be.kdg.prog6.project.restaurantmanagement.domain.RestaurantId;

import java.util.List;
import java.util.Optional;

public interface LoadOrderPort {
    Optional<Order> loadOrder(OrderId orderId);
    List<Order> loadOrdersByRestaurantAndState(RestaurantId restaurantId, OrderState state);
    List<Order> loadOrdersByRestaurantAndStates(RestaurantId restaurantId, List<OrderState> states);
    List<Order> loadOverdueOrders();
}
