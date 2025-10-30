package be.kdg.prog6.project.restaurantmanagement.port.in.usecases;


import be.kdg.prog6.project.restaurantmanagement.domain.Dish;
import be.kdg.prog6.project.restaurantmanagement.domain.RestaurantId;

import java.util.List;
import java.util.UUID;

public interface GetAllDishesUseCase {
    List<Dish> getAllDishesByRestaurant(RestaurantId restaurantId);
}
