package be.kdg.prog6.project.restaurantmanagement.core;

import be.kdg.prog6.project.restaurantmanagement.domain.DishId;
import be.kdg.prog6.project.restaurantmanagement.domain.Restaurant;
import be.kdg.prog6.project.restaurantmanagement.domain.RestaurantId;
import be.kdg.prog6.project.restaurantmanagement.port.in.command.MarkDishOutOfStockCommand;
import be.kdg.prog6.project.restaurantmanagement.port.in.usecases.MarkDishOutOfStockUseCase;
import be.kdg.prog6.project.restaurantmanagement.port.out.LoadRestaurantPort;
import be.kdg.prog6.project.restaurantmanagement.port.out.SaveRestaurantPort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MarkDishOutOfStockUseCaseImpl implements MarkDishOutOfStockUseCase {
    private final LoadRestaurantPort loadRestaurantPort;
    private final List<SaveRestaurantPort> saveRestaurantPorts;

    public MarkDishOutOfStockUseCaseImpl(LoadRestaurantPort loadRestaurantPort, List<SaveRestaurantPort> saveRestaurantPorts) {
        this.loadRestaurantPort = loadRestaurantPort;
        this.saveRestaurantPorts = saveRestaurantPorts;
    }

    @Override
    public void markOutOfStock(MarkDishOutOfStockCommand command) {
        Restaurant restaurant = loadRestaurantPort.loadByRestaurantId(new RestaurantId(command.restaurantId()))
                .orElseThrow(() -> new IllegalArgumentException("Restaurant not found: " + command.restaurantId()));
        restaurant.markDishOutOfStock(new DishId(command.dishId()));
        saveRestaurantPorts.forEach(port -> port.save(restaurant));
    }
}
