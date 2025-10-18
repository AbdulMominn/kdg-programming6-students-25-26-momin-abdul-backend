package be.kdg.prog6.project.domain.entities.Ids;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.UUID;

public record OwnerId(
        UUID owner_id
) {
    public static OwnerId of(UUID uuid) {
        return new OwnerId(uuid);
    }

}
