package be.kdg.prog6.project.adapters.in.request;

import be.kdg.prog6.project.domain.entities.Ids.OwnerId;
import be.kdg.prog6.project.domain.entities.restaurant.OpeningHours;
import be.kdg.prog6.project.domain.valueobjects.Address;
import be.kdg.prog6.project.domain.valueobjects.CuisineType;

import java.time.LocalTime;
import java.util.List;

public record CreateRestaurantRequest(
        String Name,
        Address address,
        String email,
        List<String> pictureUrl,
        CuisineType cuisineType,
        LocalTime preparation_time,
        OpeningHours openingHours,
        OwnerId ownerId
) {
}
