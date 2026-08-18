package be.kdg.prog6.project.ordermanagement.port.in.usecases;

import be.kdg.prog6.project.ordermanagement.port.in.command.MarkOrderReadyCommand;

public interface MarkOrderReadyUseCase {
    void markOrderReady(MarkOrderReadyCommand command);
}
