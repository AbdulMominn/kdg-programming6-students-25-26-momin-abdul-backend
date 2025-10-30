package be.kdg.prog6.project.restaurantmanagement.domain;

import java.util.UUID;

public record RestaurantId(

        UUID restaurant_id

) {



    public static RestaurantId create() {
        return new RestaurantId(UUID.randomUUID());
    }
    @Override
    public String toString() {
        return restaurant_id.toString();
    }

}
