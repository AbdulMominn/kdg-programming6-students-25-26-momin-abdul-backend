package be.kdg.prog6.project.restaurantmanagement.adapter.in.response;

import be.kdg.prog6.project.restaurantmanagement.domain.valueobjects.DishStatus;
import be.kdg.prog6.project.restaurantmanagement.domain.valueobjects.DishType;
import be.kdg.prog6.project.restaurantmanagement.domain.valueobjects.FoodTags;

import java.util.Set;

// Customer-facing DTO
public record CustomerDishDTO(
        String id,
        String name,
        DishType dishType,
        Set<FoodTags> foodTags,
        double price,
        String pictureUrl,
        DishStatus state,
        boolean outOfStock
) {}
