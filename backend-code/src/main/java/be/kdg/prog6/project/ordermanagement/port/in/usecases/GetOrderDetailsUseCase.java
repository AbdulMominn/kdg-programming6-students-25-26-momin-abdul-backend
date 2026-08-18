package be.kdg.prog6.project.ordermanagement.port.in.usecases;

import be.kdg.prog6.project.ordermanagement.domain.Order;
import be.kdg.prog6.project.ordermanagement.port.in.command.GetOrderDetailsCommand;

public interface GetOrderDetailsUseCase {
    Order getOrderDetails(GetOrderDetailsCommand command);
}
