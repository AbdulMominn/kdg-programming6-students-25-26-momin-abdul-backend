package be.kdg.prog6.project.restaurantmanagement.adapter.in.request;

import be.kdg.prog6.project.restaurantmanagement.domain.valueobjects.DishType;
import be.kdg.prog6.project.restaurantmanagement.domain.valueobjects.FoodTags;

import java.util.Set;

public record EditDishRequest(
        String draftName,
        Double draftPrice,
        DishType draftFoodType,
        Set<FoodTags> draftFoodTags,
        String draftPictureUrl
) {}

