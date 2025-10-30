package be.kdg.prog6.project.restaurantmanagement.core;

import be.kdg.prog6.project.restaurantmanagement.domain.Dish;
import be.kdg.prog6.project.restaurantmanagement.domain.Restaurant;
import be.kdg.prog6.project.restaurantmanagement.domain.RestaurantId;
import be.kdg.prog6.project.restaurantmanagement.port.in.usecases.GetAllDishesUseCase;
import be.kdg.prog6.project.restaurantmanagement.port.out.LoadRestaurantPort;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
public class GetAllDishesUseCaseImpl implements GetAllDishesUseCase {
     private final LoadRestaurantPort loadRestaurantPort;

    public GetAllDishesUseCaseImpl(LoadRestaurantPort loadRestaurantPort) {
        this.loadRestaurantPort = loadRestaurantPort;
    }

    @Override
    public List<Dish> getAllDishesByRestaurant(RestaurantId restaurantId){
        Optional<Restaurant> restaurant = this.loadRestaurantPort.loadByRestaurantId(restaurantId);
        List<Dish> allDishes = restaurant.map(Restaurant::getDishes).orElse(Collections.emptyList());
        return allDishes;
    }

}
