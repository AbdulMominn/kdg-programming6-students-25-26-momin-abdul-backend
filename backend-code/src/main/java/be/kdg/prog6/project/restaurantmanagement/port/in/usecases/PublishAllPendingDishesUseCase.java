package be.kdg.prog6.project.restaurantmanagement.port.in.usecases;

import be.kdg.prog6.project.restaurantmanagement.port.in.command.PublishAllPendingDishesCommand;

public interface PublishAllPendingDishesUseCase {
    int publishAllPendingDishes(PublishAllPendingDishesCommand command);
}