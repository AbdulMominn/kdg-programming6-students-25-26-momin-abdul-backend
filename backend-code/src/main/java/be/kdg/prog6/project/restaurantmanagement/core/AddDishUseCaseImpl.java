package be.kdg.prog6.project.restaurantmanagement.core;

import be.kdg.prog6.project.restaurantmanagement.domain.*;
import be.kdg.prog6.project.restaurantmanagement.domain.valueobjects.DishStatus;
import be.kdg.prog6.project.restaurantmanagement.port.in.command.AddDishCommand;
import be.kdg.prog6.project.restaurantmanagement.port.in.usecases.AddDishUseCase;
import be.kdg.prog6.project.restaurantmanagement.port.out.LoadRestaurantPort;
import be.kdg.prog6.project.restaurantmanagement.port.out.SaveRestaurantPort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class AddDishUseCaseImpl implements AddDishUseCase {
    private final LoadRestaurantPort loadRestaurantPort;
    private final List<SaveRestaurantPort>  saveRestaurantPorts;


    public AddDishUseCaseImpl(LoadRestaurantPort loadRestaurantPort, List<SaveRestaurantPort> saveRestaurantPorts) {
        this.loadRestaurantPort = loadRestaurantPort;
        this.saveRestaurantPorts = saveRestaurantPorts;
    }

    @Override
    public void handle(AddDishCommand command) {
        Optional<Restaurant> maybeRestaurant = loadRestaurantPort.loadByRestaurantId(new RestaurantId(command.restaurantId()));

        if (maybeRestaurant.isEmpty()) {
            throw new IllegalArgumentException("Restaurant not found: " + command.restaurantId());
        }

        Restaurant restaurant = maybeRestaurant.get();

        Dish newDish = new Dish(
                command.name(),
                command.type(),
                command.tags(),
                command.price(),
                command.picture(),
                DishStatus.DRAFT
        );

        restaurant.addDish(newDish);
        saveRestaurantPorts.forEach(port -> port.save(restaurant));
    }
}
