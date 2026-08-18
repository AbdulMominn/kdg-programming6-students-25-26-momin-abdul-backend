package be.kdg.prog6.project.restaurantmanagement.core;


import be.kdg.prog6.project.ordermanagement.domain.Coordinates;
import be.kdg.prog6.project.ordermanagement.domain.valueobjects.OrderState;
import be.kdg.prog6.project.ordermanagement.port.out.LoadOrderPort;
import be.kdg.prog6.project.restaurantmanagement.domain.Restaurant;
import be.kdg.prog6.project.restaurantmanagement.domain.RestaurantId;
import be.kdg.prog6.project.restaurantmanagement.domain.valueobjects.DeliveryTimeEstimate;
import be.kdg.prog6.project.restaurantmanagement.port.in.usecases.CalculateDeliveryTimeUseCase;
import be.kdg.prog6.project.restaurantmanagement.port.out.LoadRestaurantPort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CalculateDeliveryTimeUseCaseImpl implements CalculateDeliveryTimeUseCase {

    private final LoadRestaurantPort loadRestaurantPort;
    private final LoadOrderPort loadOrderPort;

    public CalculateDeliveryTimeUseCaseImpl(LoadRestaurantPort loadRestaurantPort, LoadOrderPort loadOrderPort) {
        this.loadRestaurantPort = loadRestaurantPort;
        this.loadOrderPort = loadOrderPort;
    }

    @Override
    public DeliveryTimeEstimate calculateForRestaurant(RestaurantId restaurantId, Coordinates customerLocation) {
        Restaurant restaurant = loadRestaurantPort.loadByRestaurantId(restaurantId)
                .orElseThrow(() -> new IllegalArgumentException("Restaurant not found"));

        int pendingOrders = loadOrderPort.loadOrdersByRestaurantAndStates(
                restaurantId,
                List.of(OrderState.PENDING_DECISION, OrderState.ACCEPTED)
        ).size();

        Coordinates restaurantLocation = restaurant.getAddress().toCoordinates();

        return DeliveryTimeEstimate.calculate(
                restaurantLocation,
                customerLocation,
                restaurant.getPreparation_time(),
                pendingOrders
        );
    }
}
