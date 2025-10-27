package be.kdg.prog6.project.common.events;

import java.time.LocalDateTime;
import java.util.UUID;

public record DishUnpublishedEvent(
        LocalDateTime eventTime,
        UUID restaurantId,
        UUID dishId
) implements DomainEvent {

    public DishUnpublishedEvent(UUID restaurantId, UUID dishId) {
        this(LocalDateTime.now(), restaurantId, dishId);
    }

    @Override
    public LocalDateTime eventDateTime() {
        return eventTime;
    }
}
