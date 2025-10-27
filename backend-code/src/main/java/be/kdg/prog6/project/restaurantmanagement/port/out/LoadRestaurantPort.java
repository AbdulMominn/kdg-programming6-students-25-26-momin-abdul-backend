package be.kdg.prog6.project.restaurantmanagement.port.out;

import be.kdg.prog6.project.restaurantmanagement.domain.OwnerId;
import be.kdg.prog6.project.restaurantmanagement.domain.Restaurant;
import be.kdg.prog6.project.restaurantmanagement.domain.RestaurantId;

import java.util.Optional;
import java.util.UUID;

public interface LoadRestaurantPort {

    Optional<Restaurant> loadBy(OwnerId ownerId);
    Optional<Restaurant> loadByRestaurantId(RestaurantId restaurantId);
}
