package be.kdg.prog6.project.restaurantmanagement.port.out;

import be.kdg.prog6.project.restaurantmanagement.domain.Restaurant;

public interface SaveRestaurantPort {

    Restaurant save(Restaurant restaurant);
}
