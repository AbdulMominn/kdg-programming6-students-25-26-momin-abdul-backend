package be.kdg.prog6.project.restaurantmanagement.port.in.usecases;

import be.kdg.prog6.project.restaurantmanagement.domain.Restaurant;
import be.kdg.prog6.project.restaurantmanagement.port.in.command.CreateRestaurantCommand;

public interface CreateRestaurantUseCase {

    Restaurant createRestaurant(CreateRestaurantCommand command) throws Exception;
}
