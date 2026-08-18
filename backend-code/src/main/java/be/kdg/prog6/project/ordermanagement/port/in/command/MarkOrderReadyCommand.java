package be.kdg.prog6.project.ordermanagement.port.in.command;

import java.util.UUID;

public record MarkOrderReadyCommand(
        UUID restaurantId,
        UUID orderId
) {
}
