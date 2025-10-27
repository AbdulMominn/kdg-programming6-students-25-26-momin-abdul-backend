package be.kdg.prog6.project.restaurantmanagement.domain;

import java.util.UUID;

public record OwnerId(
        UUID owner_id
) {
    public static OwnerId of(UUID uuid) {
        return new OwnerId(uuid);
    }

}
