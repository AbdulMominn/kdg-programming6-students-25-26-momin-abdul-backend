package be.kdg.prog6.project.restaurantmanagement.port.in.usecases;

import be.kdg.prog6.project.restaurantmanagement.port.in.command.PublishDishCommand;

public interface PublishDishUseCase {
    void publishDish(PublishDishCommand command);
}
