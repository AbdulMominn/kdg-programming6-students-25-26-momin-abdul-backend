package be.kdg.prog6.project.restaurantmanagement.port.in.command;


import java.util.UUID;

public record PublishDishCommand(

        UUID restaurantId,
        UUID dishId
) {
}
