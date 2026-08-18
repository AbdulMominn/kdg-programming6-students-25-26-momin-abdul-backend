package be.kdg.prog6.project.ordermanagement.port.in.usecases;

import be.kdg.prog6.project.ordermanagement.port.in.command.RejectOrderCommand;

public interface RejectOrderUseCase {
    void rejectOrder(RejectOrderCommand command);
}
