package be.kdg.prog6.project.ordermanagement.port.in.usecases;

import be.kdg.prog6.project.ordermanagement.domain.Order;
import be.kdg.prog6.project.ordermanagement.port.in.command.GetRestaurantOrdersCommand;

import java.util.List;

public interface GetRestaurantOrdersUseCase {
    List<Order> getPendingOrders(GetRestaurantOrdersCommand command);
    List<Order> getActiveOrders(GetRestaurantOrdersCommand command);
}
