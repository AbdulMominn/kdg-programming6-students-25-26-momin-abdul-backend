package be.kdg.prog6.project.common.events;

import be.kdg.prog6.project.restaurantmanagement.domain.RestaurantId;

import java.time.LocalDateTime;
import java.util.UUID;

public record DishPublishedEvent(

       LocalDateTime eventTime,
       UUID restaurantId,
       UUID dishId
) implements DomainEvent {

    public DishPublishedEvent(UUID restaurantId, UUID dishId) {
        this(LocalDateTime.now(), restaurantId, dishId);
    }

    @Override
    public LocalDateTime eventDateTime() {
        return eventTime;
    }

}
