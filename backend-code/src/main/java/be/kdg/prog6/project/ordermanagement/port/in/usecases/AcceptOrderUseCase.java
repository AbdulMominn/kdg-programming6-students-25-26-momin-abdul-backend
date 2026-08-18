package be.kdg.prog6.project.ordermanagement.port.in.usecases;

import be.kdg.prog6.project.ordermanagement.domain.OrderId;
import be.kdg.prog6.project.ordermanagement.port.in.command.AcceptOrderCommand;
import be.kdg.prog6.project.restaurantmanagement.domain.RestaurantId;

public interface AcceptOrderUseCase {
    void acceptOrder(AcceptOrderCommand command);
}
