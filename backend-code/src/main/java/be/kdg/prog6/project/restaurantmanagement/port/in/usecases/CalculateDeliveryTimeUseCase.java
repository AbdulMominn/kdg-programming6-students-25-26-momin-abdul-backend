package be.kdg.prog6.project.restaurantmanagement.port.in.usecases;

import be.kdg.prog6.project.ordermanagement.domain.Coordinates;
import be.kdg.prog6.project.restaurantmanagement.domain.RestaurantId;
import be.kdg.prog6.project.restaurantmanagement.domain.valueobjects.DeliveryTimeEstimate;

public interface CalculateDeliveryTimeUseCase {
    DeliveryTimeEstimate calculateForRestaurant(RestaurantId restaurantId, Coordinates customerLocation);
}
