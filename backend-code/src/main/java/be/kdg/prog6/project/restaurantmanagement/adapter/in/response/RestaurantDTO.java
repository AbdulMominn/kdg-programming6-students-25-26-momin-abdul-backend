package be.kdg.prog6.project.restaurantmanagement.adapter.in.response;

import be.kdg.prog6.project.restaurantmanagement.domain.valueobjects.CuisineType;

import java.util.List;
import java.util.Map;

public record RestaurantDTO(
        String id,
        String name,
        AddressDTO address,
        String email,
        List<String> pictureUrl,
        CuisineType cuisineType,
        int preparation_time,
        Map<String,String> openingHours,
        String ownerId,
        boolean manuallyClosed,
        boolean manuallyOpen,
        String priceRange
) {

}
