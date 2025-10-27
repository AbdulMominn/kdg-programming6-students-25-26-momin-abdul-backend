package be.kdg.prog6.project.restaurantmanagement.port.in.command;

import java.util.UUID;

public record MarkDishOutOfStockCommand(
        UUID restaurantId,
        UUID dishId
)
{

}