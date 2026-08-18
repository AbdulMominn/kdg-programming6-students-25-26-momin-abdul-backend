package be.kdg.prog6.project.restaurantmanagement.domain.valueobjects;

import be.kdg.prog6.project.ordermanagement.domain.Coordinates;

public record DeliveryTimeEstimate(
        int deliveryTimeMinutes,
        int preparationTimeMinutes,
        double busynessFactor,
        int totalEstimatedMinutes
) {
    private static final double AVERAGE_SPEED_KMH = 30.0;
    private static final double BASE_BUSYNESS_FACTOR = 1.0;
    private static final double BUSYNESS_INCREMENT = 0.2;

    public static DeliveryTimeEstimate calculate(
            Coordinates restaurantLocation,
            Coordinates customerLocation,
            int defaultPreparationTime,
            int pendingOrdersCount) {

        double distanceKm = calculateDistance(
                restaurantLocation.latitude(),
                restaurantLocation.longitude(),
                customerLocation.latitude(),
                customerLocation.longitude()
        );

        int deliveryTime = (int) Math.ceil((distanceKm / AVERAGE_SPEED_KMH) * 60);

        double busynessFactor = BASE_BUSYNESS_FACTOR + (pendingOrdersCount * BUSYNESS_INCREMENT);

        int totalMinutes = (int) Math.ceil((deliveryTime + defaultPreparationTime) * busynessFactor);

        return new DeliveryTimeEstimate(
                deliveryTime,
                defaultPreparationTime,
                busynessFactor,
                totalMinutes
        );
    }

    private static double calculateDistance(double lat1, double lon1, double lat2, double lon2) {
        final int EARTH_RADIUS_KM = 6371;

        double dLat = Math.toRadians(lat2 - lat1);
        double dLon = Math.toRadians(lon2 - lon1);

        double a = Math.sin(dLat / 2) * Math.sin(dLat / 2)
                + Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2))
                * Math.sin(dLon / 2) * Math.sin(dLon / 2);

        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));

        return EARTH_RADIUS_KM * c;
    }
}

