package be.kdg.prog6.project.restaurantmanagement.core;


import be.kdg.prog6.project.restaurantmanagement.domain.Dish;
import be.kdg.prog6.project.restaurantmanagement.domain.Restaurant;
import be.kdg.prog6.project.restaurantmanagement.domain.RestaurantId;
import be.kdg.prog6.project.restaurantmanagement.port.in.command.PublishAllPendingDishesCommand;
import be.kdg.prog6.project.restaurantmanagement.port.in.usecases.PublishAllPendingDishesUseCase;
import be.kdg.prog6.project.restaurantmanagement.port.out.LoadRestaurantPort;
import be.kdg.prog6.project.restaurantmanagement.port.out.SaveRestaurantPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class PublishAllPendingDishesUseCaseImpl implements PublishAllPendingDishesUseCase {

    private static final Logger logger = LoggerFactory.getLogger(PublishAllPendingDishesUseCaseImpl.class);

    private final LoadRestaurantPort loadRestaurantPort;
    private final List<SaveRestaurantPort> saveRestaurantPorts;

    public PublishAllPendingDishesUseCaseImpl(LoadRestaurantPort loadRestaurantPort,
                                              List<SaveRestaurantPort> saveRestaurantPorts) {
        this.loadRestaurantPort = loadRestaurantPort;
        this.saveRestaurantPorts = saveRestaurantPorts;
    }

    @Override
    public int publishAllPendingDishes(
            PublishAllPendingDishesCommand command
    ) {
        Optional<Restaurant> restaurantOptional =
                loadRestaurantPort.loadByRestaurantId(command.restaurantId());

        Restaurant restaurant = restaurantOptional.orElseThrow(
                () -> new IllegalArgumentException(
                        "Restaurant not found: " + command.restaurantId()
                )
        );

        int publishedCount = restaurant.publishAllPendingDishes();

        saveRestaurantPorts.forEach(
                saveRestaurantPort ->
                        saveRestaurantPort.save(restaurant)
        );

        return publishedCount;
    }
}