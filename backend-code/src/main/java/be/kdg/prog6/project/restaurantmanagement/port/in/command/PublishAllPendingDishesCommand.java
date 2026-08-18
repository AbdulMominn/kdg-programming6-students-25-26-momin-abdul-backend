package be.kdg.prog6.project.restaurantmanagement.port.in.command;

import be.kdg.prog6.project.restaurantmanagement.domain.RestaurantId;

public record PublishAllPendingDishesCommand(RestaurantId restaurantId) {}
