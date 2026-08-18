package be.kdg.prog6.project.common.events;



import org.springframework.modulith.events.Externalized;

import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.UUID;

@Externalized("kdg.events::#{'restaurant.' + #this.restaurantId() + '.order.ready.v1'}")
public record OrderReadyForPickupEvent(

        UUID eventId,
        LocalDateTime occurredAt,
        UUID restaurantId,
        UUID orderId

) implements DomainEvent {

    public OrderReadyForPickupEvent(UUID restaurantId, UUID orderId) {
        this(UUID.randomUUID(), LocalDateTime.now(ZoneOffset.UTC), restaurantId, orderId);
    }

    @Override
    public LocalDateTime eventDateTime() {
        return occurredAt;
    }
}