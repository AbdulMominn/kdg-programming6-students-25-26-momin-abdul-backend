package be.kdg.prog6.project.ordermanagement.adapter.in.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;

import jakarta.validation.constraints.*;

import java.util.List;

public record PlaceOrderRequest(
        @NotBlank String restaurantId,
        @NotBlank String customerName,
        @Email String customerEmail,
        @NotBlank String deliveryStreet,
        @NotBlank String deliveryNumber,
        @NotBlank String deliveryPostalCode,
        @NotBlank String deliveryCity,
        @NotBlank String deliveryCountry,
        @NotNull double deliveryLatitude,
        @NotNull double deliveryLongitude,
        @NotEmpty List<OrderItemRequest> items
) {
    public record OrderItemRequest(
            @NotBlank String dishId,
            @Min(1) int quantity
    ) {}
}
