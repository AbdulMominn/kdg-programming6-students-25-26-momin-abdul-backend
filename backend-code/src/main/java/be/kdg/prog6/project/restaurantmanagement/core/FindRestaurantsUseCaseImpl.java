package be.kdg.prog6.project.restaurantmanagement.core;

import be.kdg.prog6.project.restaurantmanagement.domain.OwnerId;
import be.kdg.prog6.project.restaurantmanagement.domain.Restaurant;
import be.kdg.prog6.project.restaurantmanagement.domain.RestaurantId;
import be.kdg.prog6.project.restaurantmanagement.port.in.usecases.FindRestaurantsUseCase;
import be.kdg.prog6.project.restaurantmanagement.port.out.LoadRestaurantPort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class FindRestaurantsUseCaseImpl implements FindRestaurantsUseCase {
    private final LoadRestaurantPort loadRestaurantPort;

    public FindRestaurantsUseCaseImpl(LoadRestaurantPort loadRestaurantPort) {
        this.loadRestaurantPort = loadRestaurantPort;
    }

    @Override
    public Restaurant findRestaurantByOwnerId(OwnerId ownerId) {
        Optional<Restaurant> restaurant = loadRestaurantPort.loadByOwnerId(ownerId);
        return restaurant.orElse(null);
    }
    @Override
    public List<Restaurant> findAllRestaurants() {
        return loadRestaurantPort.findAll();
    }

    @Override
    public Restaurant findRestaurantById(RestaurantId restaurantId) {
        return loadRestaurantPort.loadByRestaurantId(restaurantId).orElse(null);
    }
}
