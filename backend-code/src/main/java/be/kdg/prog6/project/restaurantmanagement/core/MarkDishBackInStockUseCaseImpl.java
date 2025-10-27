package be.kdg.prog6.project.restaurantmanagement.core;

import be.kdg.prog6.project.restaurantmanagement.domain.DishId;
import be.kdg.prog6.project.restaurantmanagement.domain.Restaurant;
import be.kdg.prog6.project.restaurantmanagement.domain.RestaurantId;
import be.kdg.prog6.project.restaurantmanagement.port.in.command.MarkDishBackInStockCommand;
import be.kdg.prog6.project.restaurantmanagement.port.in.usecases.MarkDishBackInStockUseCase;
import be.kdg.prog6.project.restaurantmanagement.port.out.LoadRestaurantPort;
import be.kdg.prog6.project.restaurantmanagement.port.out.SaveRestaurantPort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MarkDishBackInStockUseCaseImpl implements MarkDishBackInStockUseCase {

    private final LoadRestaurantPort loadRestaurantPort;
    private final List<SaveRestaurantPort> saveRestaurantPorts;

    public MarkDishBackInStockUseCaseImpl(LoadRestaurantPort loadRestaurantPort, List<SaveRestaurantPort> saveRestaurantPorts) {
        this.loadRestaurantPort = loadRestaurantPort;
        this.saveRestaurantPorts = saveRestaurantPorts;
    }

    @Override
    public void markBackInStock(MarkDishBackInStockCommand command) {
        Restaurant restaurant = loadRestaurantPort.loadByRestaurantId(new RestaurantId(command.restaurantId()))
                .orElseThrow(() -> new IllegalArgumentException("Restaurant not found: " + command.restaurantId()));
        restaurant.markDishBackInStock(new DishId(command.dishId()));
        saveRestaurantPorts.forEach(port -> port.save(restaurant));
    }




}
