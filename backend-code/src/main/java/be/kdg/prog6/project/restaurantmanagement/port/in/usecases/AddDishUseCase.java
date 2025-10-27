package be.kdg.prog6.project.restaurantmanagement.port.in.usecases;

import be.kdg.prog6.project.restaurantmanagement.port.in.command.AddDishCommand;

public interface AddDishUseCase {
    void handle(AddDishCommand command);
}
