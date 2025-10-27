package be.kdg.prog6.project.restaurantmanagement.core;

import be.kdg.prog6.project.restaurantmanagement.domain.DishId;
import be.kdg.prog6.project.restaurantmanagement.domain.Restaurant;
import be.kdg.prog6.project.restaurantmanagement.domain.RestaurantId;
import be.kdg.prog6.project.restaurantmanagement.port.in.command.UnpublishDishCommand;
import be.kdg.prog6.project.restaurantmanagement.port.in.usecases.UnpublishDishUseCase;
import be.kdg.prog6.project.restaurantmanagement.port.out.LoadRestaurantPort;
import be.kdg.prog6.project.restaurantmanagement.port.out.SaveRestaurantPort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UnpublishDishUseCaseImpl implements UnpublishDishUseCase {

    private final LoadRestaurantPort loadRestaurantPort;
    private final List<SaveRestaurantPort> saveRestaurantPorts;

    public UnpublishDishUseCaseImpl(LoadRestaurantPort loadRestaurantPort, List<SaveRestaurantPort> saveRestaurantPorts) {
        this.loadRestaurantPort = loadRestaurantPort;
        this.saveRestaurantPorts = saveRestaurantPorts;
    }

    @Override
    public void unpublishDish(UnpublishDishCommand command){
        Restaurant restaurant = loadRestaurantPort.loadByRestaurantId(new RestaurantId(command.restaurantId()))
                .orElseThrow(() -> new IllegalArgumentException("No restaurant found with id: " + command.restaurantId()));
        restaurant.unpublishDish(new DishId(command.dishId()));
        saveRestaurantPorts.forEach(port -> port.save(restaurant));
    }
}
