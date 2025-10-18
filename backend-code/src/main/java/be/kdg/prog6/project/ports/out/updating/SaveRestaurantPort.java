package be.kdg.prog6.project.ports.out.updating;

import be.kdg.prog6.project.domain.entities.restaurant.Restaurant;

public interface SaveRestaurantPort {

    Restaurant save(Restaurant restaurant);
}
