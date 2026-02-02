package be.kdg.prog6.project.restaurantmanagement.core;

import be.kdg.prog6.project.restaurantmanagement.domain.DishId;
import be.kdg.prog6.project.restaurantmanagement.domain.Restaurant;
import be.kdg.prog6.project.restaurantmanagement.domain.RestaurantId;
import be.kdg.prog6.project.restaurantmanagement.port.in.command.EditDishCommand;
import be.kdg.prog6.project.restaurantmanagement.port.in.usecases.EditDishUseCase;
import be.kdg.prog6.project.restaurantmanagement.port.out.LoadRestaurantPort;
import be.kdg.prog6.project.restaurantmanagement.port.out.SaveRestaurantPort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EditDishUseCaseImpl implements EditDishUseCase {

    private final LoadRestaurantPort loadRestaurantPort;
    private final List<SaveRestaurantPort> saveRestaurantPorts;

    public EditDishUseCaseImpl(LoadRestaurantPort loadRestaurantPort, List<SaveRestaurantPort> saveRestaurantPorts) {
        this.loadRestaurantPort = loadRestaurantPort;
        this.saveRestaurantPorts = saveRestaurantPorts;
    }

    @Override
    public void editDish(EditDishCommand command) {
        Restaurant restaurant = loadRestaurantPort.loadByRestaurantId(new RestaurantId(command.restaurantId()))
                .orElseThrow(() -> new IllegalArgumentException("No restaurant found with id: " + command.restaurantId()));
        System.out.println("New update on draft before publish: " +
                command.dishId() + ", " +
                command.name() + ", " +
                command.picture() + ", " +
                command.price() + ", " +
                command.type() + ", " +
                command.tags());
        restaurant.editDish(new DishId(command.dishId()), command.name(), command.price(), command.type(), command.tags(), command.picture());
        saveRestaurantPorts.forEach(port -> port.save(restaurant));
    }
}
