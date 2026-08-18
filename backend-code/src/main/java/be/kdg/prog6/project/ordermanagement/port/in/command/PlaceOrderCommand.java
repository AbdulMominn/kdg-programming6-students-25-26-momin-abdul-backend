package be.kdg.prog6.project.ordermanagement.port.in.command;

import be.kdg.prog6.project.restaurantmanagement.domain.RestaurantId;

import java.util.List;
import java.util.UUID;

public record PlaceOrderCommand(
        UUID restaurantId,
        String customerName,
        String customerEmail,
        String deliveryStreet,
        String deliveryNumber,
        String deliveryPostalCode,
        String deliveryCity,
        String deliveryCountry,
        double deliveryLatitude,
        double deliveryLongitude,
        List<OrderItemDto> items
) {

    public record OrderItemDto(
            String dishId,
            int quantity) {

    }
}
