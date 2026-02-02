package be.kdg.prog6.project.restaurantmanagement.adapter.in.response;

import be.kdg.prog6.project.restaurantmanagement.domain.DishId;
import be.kdg.prog6.project.restaurantmanagement.domain.valueobjects.DishStatus;
import be.kdg.prog6.project.restaurantmanagement.domain.valueobjects.DishType;
import be.kdg.prog6.project.restaurantmanagement.domain.valueobjects.FoodTags;

import java.util.Set;

public record DishDTO(
        String id,
        String name,
        String draftName,
        DishType dishType,
        DishType draftDishType,
        Set<FoodTags> foodTags,
        double price,
        double draftPrice,
        String pictureUrl,
        String draftPictureUrl,
        Set<FoodTags> draftFoodTags,
        DishStatus state,
        boolean outOfStock,
        boolean hasPendingChanges
) {}

