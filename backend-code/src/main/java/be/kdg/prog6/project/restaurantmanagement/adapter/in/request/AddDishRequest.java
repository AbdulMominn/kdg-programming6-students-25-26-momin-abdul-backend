package be.kdg.prog6.project.restaurantmanagement.adapter.in.request;

import be.kdg.prog6.project.restaurantmanagement.domain.valueobjects.DishType;
import be.kdg.prog6.project.restaurantmanagement.domain.valueobjects.FoodTags;

import java.util.Set;

public record AddDishRequest(

        String name,
        double price,
        DishType type,
        Set<FoodTags> tags,
        String picture
) {
}
