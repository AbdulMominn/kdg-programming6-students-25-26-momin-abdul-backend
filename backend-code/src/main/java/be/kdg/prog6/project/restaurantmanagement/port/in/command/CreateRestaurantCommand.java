package be.kdg.prog6.project.restaurantmanagement.port.in.command;

import be.kdg.prog6.project.restaurantmanagement.domain.valueobjects.OpeningHours;
import be.kdg.prog6.project.restaurantmanagement.domain.valueobjects.Address;
import be.kdg.prog6.project.restaurantmanagement.domain.valueobjects.CuisineType;

import java.util.List;
import java.util.UUID;

public record CreateRestaurantCommand(
        String Name,
        Address address,
        String email,
        List<String> pictureUrl,
        CuisineType cuisineType,
        int preparation_time,
        OpeningHours openingHours,
        UUID ownerId
) {
}
