package be.kdg.prog6.project.restaurantmanagement.port.in.usecases;

import be.kdg.prog6.project.restaurantmanagement.domain.OwnerId;
import be.kdg.prog6.project.restaurantmanagement.domain.Restaurant;
import be.kdg.prog6.project.restaurantmanagement.domain.RestaurantId;

import java.util.List;


public interface FindRestaurantsUseCase {

    Restaurant findRestaurantByOwnerId(OwnerId ownerId);
    List<Restaurant> findAllRestaurants();
    Restaurant findRestaurantById(RestaurantId restaurantId);
}
