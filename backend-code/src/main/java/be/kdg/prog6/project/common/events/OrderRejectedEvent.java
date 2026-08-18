package be.kdg.prog6.project.common.events;


import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.UUID;

public record OrderRejectedEvent(

        LocalDateTime eventDateTime,
        UUID restaurantId,
        UUID orderId,
        String reason

) implements DomainEvent {

    public OrderRejectedEvent(UUID restaurantId, UUID orderId, String reason) {
        this(LocalDateTime.now(ZoneOffset.UTC), restaurantId, orderId, reason);
    }
}