package be.kdg.prog6.project.restaurantmanagement.port.out;

import be.kdg.prog6.project.restaurantmanagement.domain.OwnerId;
import be.kdg.prog6.project.restaurantmanagement.domain.Restaurant;
import be.kdg.prog6.project.restaurantmanagement.domain.RestaurantId;

import java.util.List;
import java.util.Optional;

public interface LoadRestaurantPort {

    Optional<Restaurant> loadByOwnerId(OwnerId ownerId);
    Optional<Restaurant> loadByRestaurantId(RestaurantId restaurantId);
    List<Restaurant> findAll();
}
