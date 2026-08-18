package be.kdg.prog6.project.ordermanagement.adapter.in.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public record OrderDTO(
        String orderId,
        String restaurantId,
        CustomerDto customer,
        DeliveryAddressDto deliveryAddress,
        List<OrderItemDto> items,
        BigDecimal totalAmount,
        String state,
        String rejectionReason,
        LocalDateTime placedAt,
        LocalDateTime decisionDeadline,
        LocalDateTime acceptedAt,
        LocalDateTime readyAt,
        LocalDateTime pickedUpAt,
        LocalDateTime deliveredAt,
        CoordinatesDto currentCourierLocation
) {
    public record CustomerDto(String name, String email) {}

    public record DeliveryAddressDto(
            String street,
            String number,
            String postalCode,
            String city,
            String country,
            Double latitude,
            Double longitude
    ) {}

    public record OrderItemDto(
            String dishId,
            String dishName,
            BigDecimal priceAtOrder,
            int quantity,
            BigDecimal totalPrice
    ) {}

    public record CoordinatesDto(double latitude, double longitude) {}
}
