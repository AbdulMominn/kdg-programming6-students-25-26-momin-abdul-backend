package be.kdg.prog6.project.domain.entities.Ids;

import java.util.UUID;

public record RestaurantId(

        UUID restaurant_id

) {



    public static RestaurantId create() {
        return new RestaurantId(UUID.randomUUID());
    }

}
