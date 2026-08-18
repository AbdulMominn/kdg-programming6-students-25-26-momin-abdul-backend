package be.kdg.prog6.project.ordermanagement.port.in.command;


import be.kdg.prog6.project.ordermanagement.domain.OrderId;
import be.kdg.prog6.project.restaurantmanagement.domain.RestaurantId;

import java.util.UUID;

public record RejectOrderCommand(
        UUID restaurantId,
        UUID orderId,
        String reason
) {}