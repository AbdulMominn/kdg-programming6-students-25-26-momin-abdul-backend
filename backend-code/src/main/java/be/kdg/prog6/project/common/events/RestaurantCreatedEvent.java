package be.kdg.prog6.project.common.events;

import be.kdg.prog6.project.restaurantmanagement.domain.valueobjects.Address;
import be.kdg.prog6.project.restaurantmanagement.domain.valueobjects.CuisineType;
import be.kdg.prog6.project.restaurantmanagement.domain.valueobjects.OpeningHours;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public record RestaurantCreatedEvent(
        LocalDateTime eventTime,
        UUID ownerId,
        UUID restaurantId,
        String restaurantName,
        Address address,
        String email,
        List<String> pictureUrl,
        CuisineType cuisineType,
        int preparation_time,
        OpeningHours openingHours
) implements DomainEvent {

    public RestaurantCreatedEvent(UUID ownerId, UUID restaurantId, String restaurantName, Address address, String email, List<String> picturesUrl, CuisineType cuisineType, int preparation_time, OpeningHours openingHours) {
        this(LocalDateTime.now(), ownerId, restaurantId,restaurantName, address,email,picturesUrl, cuisineType, preparation_time,openingHours);
    }

    @Override
    public LocalDateTime eventDateTime() {
        return eventTime;
    }
}
