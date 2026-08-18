package be.kdg.prog6.project.common.events;

import java.time.LocalDateTime;
import java.util.UUID;

public record OrderDeliveredEvent(
        UUID eventId,
        LocalDateTime occurredAt,
        UUID restaurantId,
        UUID orderId
) {}