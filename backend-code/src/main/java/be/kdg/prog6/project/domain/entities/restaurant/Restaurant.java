package be.kdg.prog6.project.domain.entities.restaurant;

import be.kdg.prog6.project.domain.entities.Ids.OwnerId;
import be.kdg.prog6.project.domain.entities.Ids.RestaurantId;
import be.kdg.prog6.project.domain.valueobjects.*;

import java.time.LocalTime;
import java.util.List;

public class Restaurant {

    private final RestaurantId id;
    private final String Name;
    private final OwnerId ownerId;
    private final Address address;
    private final Dish dish;
    private final DishStatus dishStatus;
    private final Menu menu;
    private final String email;
    private final List<String> picturesUrl;
    private final CuisineType cuisineType;
    private final LocalTime preparation_time;
    private final OpeningHours  openingHours;

    public Restaurant(RestaurantId id, String name, OwnerId ownerId, Address address, Dish dish, DishStatus dishStatus, Menu menu, String email, List<String> picturesUrl, CuisineType cuisineType, LocalTime preparation_time, OpeningHours openingHours) {
        this.id = id;
        Name = name;
        this.ownerId = ownerId;
        this.address = address;
        this.dish = dish;
        this.dishStatus = dishStatus;
        this.menu = menu;
        this.email = email;
        this.picturesUrl = picturesUrl;
        this.cuisineType = cuisineType;
        this.preparation_time = preparation_time;
        this.openingHours = openingHours;
    }
}




