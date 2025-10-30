package be.kdg.prog6.project.restaurantmanagement.core;

import be.kdg.prog6.project.restaurantmanagement.domain.OwnerId;
import be.kdg.prog6.project.restaurantmanagement.domain.Restaurant;
import be.kdg.prog6.project.restaurantmanagement.domain.valueobjects.OpeningHours;
import be.kdg.prog6.project.restaurantmanagement.port.in.command.CreateRestaurantCommand;
import be.kdg.prog6.project.restaurantmanagement.port.in.usecases.CreateRestaurantUseCase;
import be.kdg.prog6.project.restaurantmanagement.port.out.LoadRestaurantPort;
import be.kdg.prog6.project.restaurantmanagement.port.out.SaveRestaurantPort;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Service
public class CreateRestaurantUseCaseImpl implements CreateRestaurantUseCase {

    private final LoadRestaurantPort loadRestaurantPort;
    private final List<SaveRestaurantPort> saveRestaurantPorts;

    public CreateRestaurantUseCaseImpl(LoadRestaurantPort loadRestaurantPort, List<SaveRestaurantPort> saveRestaurantPorts) {
        this.loadRestaurantPort = loadRestaurantPort;
        this.saveRestaurantPorts = saveRestaurantPorts;
    }


    @Override
    @Transactional
    public Restaurant createRestaurant(CreateRestaurantCommand command) throws Exception {

        OpeningHours openingHours = OpeningHours.from(command.openingHours().toMap());

        // Step 1: Check if a restaurant already exists for this owner
        OwnerId owner = OwnerId.of(command.ownerId());
        Optional<Restaurant> existing = loadRestaurantPort.loadByOwnerId(owner);
        if (existing.isPresent()) {
            throw new IllegalStateException("Restaurant already exists for this owner");
        }
        Restaurant restaurant = Restaurant.createRestaurantForOwner(owner, command.Name(), command.address(),command.email(), command.pictureUrl(), command.cuisineType(), command.preparation_time() , openingHours);

        saveRestaurantPorts.forEach(port -> port.save(restaurant));

        // Step 4: Return created restaurant
        return restaurant;
    }
}