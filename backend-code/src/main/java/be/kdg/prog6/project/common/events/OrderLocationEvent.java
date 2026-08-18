package be.kdg.prog6.project.common.events;

import java.time.LocalDateTime;
import java.util.UUID;

public record OrderLocationEvent(
        UUID eventId,
        LocalDateTime occurredAt,
        UUID restaurantId,
        UUID orderId,
        LocationData location
) {
    public record LocationData(
            double lat,
            double lng
    ) {}
}