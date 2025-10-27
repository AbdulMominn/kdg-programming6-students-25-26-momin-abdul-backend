package be.kdg.prog6.project.restaurantmanagement.port.in.usecases;

import be.kdg.prog6.project.restaurantmanagement.port.in.command.UnpublishDishCommand;

public interface UnpublishDishUseCase {
    void unpublishDish(UnpublishDishCommand command);
}
