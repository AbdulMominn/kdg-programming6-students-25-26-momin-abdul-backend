package be.kdg.prog6.project.common.events;



import org.springframework.modulith.events.Externalized;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.UUID;

@Externalized("kdg.events::#{'restaurant.' + #this.restaurantId() + '.order.placed.v1'}")
public record OrderPlacedEvent(
        LocalDateTime eventDateTime,
        UUID restaurantId,
        UUID orderId,
        String customerName,
        BigDecimal totalAmount
) implements DomainEvent {
    public OrderPlacedEvent(UUID restaurantId, UUID orderId, String customerName, BigDecimal totalAmount) {
        this(LocalDateTime.now(ZoneOffset.UTC), restaurantId, orderId, customerName, totalAmount);
    }
}