package be.kdg.prog6.project.restaurantmanagement.adapter.in.response;

public record DeliveryTimeEstimateDTO(
        int deliveryTimeMinutes,
        int preparationTimeMinutes,
        double busynessFactor,
        int totalEstimatedMinutes
) {}
