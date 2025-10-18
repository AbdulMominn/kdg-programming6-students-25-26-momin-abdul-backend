package be.kdg.prog6.project.ports.in.usecase;

import be.kdg.prog6.project.adapters.in.request.CreateRestaurantRequest;
import be.kdg.prog6.project.domain.entities.restaurant.Restaurant;
import be.kdg.prog6.project.ports.in.command.CreateRestaurantCommand;

public interface CreateRestaurantUseCase {

    Restaurant createRestaurant(CreateRestaurantCommand command) throws Exception;
}
