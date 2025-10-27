package be.kdg.prog6.project.restaurantmanagement.adapter.in.request;

import be.kdg.prog6.project.restaurantmanagement.domain.valueobjects.DishType;
import be.kdg.prog6.project.restaurantmanagement.domain.valueobjects.FoodTags;

public record AddDishRequest(

        String name,
        double price,
        DishType type,
        FoodTags tags,
        String picture
) {
}
