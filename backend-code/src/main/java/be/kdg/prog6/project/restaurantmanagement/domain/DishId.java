package be.kdg.prog6.project.restaurantmanagement.domain;

import java.util.UUID;

public record DishId(
        UUID dish_id
) {
    public static DishId create() {
        return new DishId(UUID.randomUUID());
    }

    @Override
    public String toString() {
        return dish_id.toString();
    }
}
