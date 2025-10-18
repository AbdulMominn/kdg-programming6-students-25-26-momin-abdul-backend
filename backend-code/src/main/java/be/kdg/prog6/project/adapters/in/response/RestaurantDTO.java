package be.kdg.prog6.project.adapters.in.response;

import be.kdg.prog6.project.domain.entities.Ids.OwnerId;
import be.kdg.prog6.project.domain.entities.restaurant.Restaurant;
import be.kdg.prog6.project.domain.valueobjects.OpeningHours;
import be.kdg.prog6.project.domain.valueobjects.Address;
import be.kdg.prog6.project.domain.valueobjects.CuisineType;

import java.time.DayOfWeek;
import java.time.LocalTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public record RestaurantDTO(
        String Name,
        AddressDTO address,
        String email,
        List<String> pictureUrl,
        CuisineType cuisineType,
        int preparation_time,
        Map<String,String> openingHours,
        String ownerId
) {

}
