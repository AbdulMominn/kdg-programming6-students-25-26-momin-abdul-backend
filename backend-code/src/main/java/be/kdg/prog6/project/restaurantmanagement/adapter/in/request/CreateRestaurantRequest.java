package be.kdg.prog6.project.restaurantmanagement.adapter.in.request;

import be.kdg.prog6.project.restaurantmanagement.adapter.in.response.AddressDTO;
import be.kdg.prog6.project.restaurantmanagement.domain.valueobjects.CuisineType;

import java.util.List;
import java.util.Map;
import java.util.UUID;

public record CreateRestaurantRequest(
        String name,
        AddressDTO address,
        String email,
        List<String> pictureUrl,
        CuisineType cuisineType,
        int preparation_time,
        Map<String, String> openingHours
) {
}
