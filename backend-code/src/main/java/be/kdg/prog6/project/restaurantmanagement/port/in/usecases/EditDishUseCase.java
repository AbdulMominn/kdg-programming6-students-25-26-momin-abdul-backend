package be.kdg.prog6.project.restaurantmanagement.port.in.usecases;

import be.kdg.prog6.project.restaurantmanagement.port.in.command.EditDishCommand;

public interface EditDishUseCase {
    void editDish(EditDishCommand command);
}
