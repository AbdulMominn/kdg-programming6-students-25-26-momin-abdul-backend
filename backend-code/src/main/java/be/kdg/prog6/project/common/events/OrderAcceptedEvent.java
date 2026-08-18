package be.kdg.prog6.project.common.events;




import org.springframework.modulith.events.Externalized;

import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.UUID;

@Externalized("kdg.events::#{'restaurant.' + #this.restaurantId() + '.order.accepted.v1'}")
public record OrderAcceptedEvent(
        UUID eventId,
        LocalDateTime occurredAt,
        UUID restaurantId,
        UUID orderId,
        AddressData pickupAddress,
        CoordinatesData pickupCoordinates,
        AddressData dropoffAddress,
        CoordinatesData dropoffCoordinates
) implements DomainEvent {

    public OrderAcceptedEvent(
            UUID restaurantId,
            UUID orderId,
            AddressData pickupAddress,
            CoordinatesData pickupCoordinates,
            AddressData dropOffAddress,
            CoordinatesData dropOffCoordinates) {
        this(UUID.randomUUID(), LocalDateTime.now(ZoneOffset.UTC), restaurantId, orderId,
                pickupAddress, pickupCoordinates, dropOffAddress, dropOffCoordinates);
    }

    @Override
    public LocalDateTime eventDateTime() {
        return occurredAt;
    }


    public record AddressData(
            String street,
            String number,
            String postalCode,
            String city
    ) {}

    public record CoordinatesData(
            double lat,
            double lng
    ) {}
}