package be.kdg.prog6.project.restaurantmanagement.port.in.command;

import be.kdg.prog6.project.restaurantmanagement.domain.valueobjects.DishType;
import be.kdg.prog6.project.restaurantmanagement.domain.valueobjects.FoodTags;

import java.util.UUID;

public record EditDishCommand(
     UUID restaurantId,
     UUID dishId,
     String name,
     double price,
     DishType type,
     FoodTags tags,
     String picture
) {
}
