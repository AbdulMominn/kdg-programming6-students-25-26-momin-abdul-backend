package be.kdg.prog6.project.common.events;

import be.kdg.prog6.project.restaurantmanagement.domain.DishId;
import be.kdg.prog6.project.restaurantmanagement.domain.RestaurantId;

import java.time.LocalDateTime;
import java.util.UUID;

public record DishEditedEvent(

        LocalDateTime eventTime,
        UUID restaurantId,
        UUID dishId,
        String name,
        double price

) implements DomainEvent {

    public DishEditedEvent(UUID restaurantId, UUID dishId, String name, double price) {
        this(LocalDateTime.now(), restaurantId, dishId, name, price);
    }

    @Override
    public LocalDateTime eventDateTime() {
        return eventTime;
    }
}
