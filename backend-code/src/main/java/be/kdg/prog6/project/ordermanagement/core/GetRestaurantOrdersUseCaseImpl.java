package be.kdg.prog6.project.ordermanagement.core;

import be.kdg.prog6.project.ordermanagement.domain.Order;
import be.kdg.prog6.project.ordermanagement.domain.valueobjects.OrderState;
import be.kdg.prog6.project.ordermanagement.port.in.command.GetRestaurantOrdersCommand;
import be.kdg.prog6.project.ordermanagement.port.in.usecases.GetRestaurantOrdersUseCase;
import be.kdg.prog6.project.ordermanagement.port.out.LoadOrderPort;
import be.kdg.prog6.project.restaurantmanagement.domain.RestaurantId;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GetRestaurantOrdersUseCaseImpl implements GetRestaurantOrdersUseCase {

    private final LoadOrderPort loadOrderPort;

    public GetRestaurantOrdersUseCaseImpl(LoadOrderPort loadOrderPort) {
        this.loadOrderPort = loadOrderPort;
    }

    @Override
    public List<Order> getPendingOrders(GetRestaurantOrdersCommand command) {
        RestaurantId restaurantId = new RestaurantId(command.restaurantId());
        return loadOrderPort.loadOrdersByRestaurantAndState(restaurantId, OrderState.PENDING_DECISION);
    }

    @Override
    public List<Order> getActiveOrders(GetRestaurantOrdersCommand command) {
        RestaurantId restaurantId = new RestaurantId(command.restaurantId());
        return loadOrderPort.loadOrdersByRestaurantAndStates(
                restaurantId,
                List.of(OrderState.ACCEPTED, OrderState.READY_FOR_PICKUP, OrderState.PICKED_UP)
        );
    }
}