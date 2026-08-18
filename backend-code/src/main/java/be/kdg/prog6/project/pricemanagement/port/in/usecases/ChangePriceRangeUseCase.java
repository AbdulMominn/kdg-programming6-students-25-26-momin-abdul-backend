package be.kdg.prog6.project.pricemanagement.port.in.usecases;

import be.kdg.prog6.project.pricemanagement.port.in.commands.ChangePriceRangeCommand;

public interface ChangePriceRangeUseCase {
    void changeRange(ChangePriceRangeCommand command);
}