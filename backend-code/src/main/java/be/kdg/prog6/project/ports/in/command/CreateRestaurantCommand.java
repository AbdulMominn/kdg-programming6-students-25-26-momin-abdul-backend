package be.kdg.prog6.project.ports.in.command;

import be.kdg.prog6.project.adapters.in.response.AddressDTO;
import be.kdg.prog6.project.domain.entities.Ids.OwnerId;
import be.kdg.prog6.project.domain.valueobjects.OpeningHours;
import be.kdg.prog6.project.domain.valueobjects.Address;
import be.kdg.prog6.project.domain.valueobjects.CuisineType;

import java.time.LocalTime;
import java.util.List;
import java.util.Map;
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
