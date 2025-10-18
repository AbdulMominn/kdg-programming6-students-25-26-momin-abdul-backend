package be.kdg.prog6.project.ports.out.loading;

import be.kdg.prog6.project.adapters.out.persistence.RestaurantJpaEntity;
import be.kdg.prog6.project.domain.entities.Ids.OwnerId;
import be.kdg.prog6.project.domain.entities.restaurant.Restaurant;

import java.util.Optional;

public interface LoadRestaurantPort {

    Optional<Restaurant> loadBy(OwnerId ownerId);
}
