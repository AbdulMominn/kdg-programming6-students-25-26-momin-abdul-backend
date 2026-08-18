package be.kdg.prog6.project.ordermanagement.domain;

import java.util.UUID;

public record OrderId(UUID id) {
    public OrderId() {
        this(UUID.randomUUID());
    }

    public static OrderId of(String id) {
        return new OrderId(UUID.fromString(id));
    }
}