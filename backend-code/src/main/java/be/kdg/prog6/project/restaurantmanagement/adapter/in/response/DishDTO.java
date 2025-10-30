package be.kdg.prog6.project.restaurantmanagement.adapter.in.response;

import be.kdg.prog6.project.restaurantmanagement.domain.DishId;
import be.kdg.prog6.project.restaurantmanagement.domain.valueobjects.DishStatus;
import be.kdg.prog6.project.restaurantmanagement.domain.valueobjects.DishType;
import be.kdg.prog6.project.restaurantmanagement.domain.valueobjects.FoodTags;

public record DishDTO(
      String id,
      String name,
      DishType dishType,
      FoodTags foodTags,
      double price,
      String pictureUrl,
      DishStatus state,
      boolean outOfStock
) {
}
