package be.kdg.prog6.project.ordermanagement.core;

import be.kdg.prog6.project.ordermanagement.domain.Order;
import be.kdg.prog6.project.ordermanagement.domain.OrderId;
import be.kdg.prog6.project.ordermanagement.domain.exceptions.OrderNotFoundException;
import be.kdg.prog6.project.ordermanagement.port.in.command.GetOrderDetailsCommand;
import be.kdg.prog6.project.ordermanagement.port.in.usecases.GetOrderDetailsUseCase;
import be.kdg.prog6.project.ordermanagement.port.out.LoadOrderPort;
import org.springframework.stereotype.Service;

@Service
public class GetOrderDetailsUseCaseImpl implements GetOrderDetailsUseCase {

    private final LoadOrderPort loadOrderPort;

    public GetOrderDetailsUseCaseImpl(LoadOrderPort loadOrderPort) {
        this.loadOrderPort = loadOrderPort;
    }

    @Override
    public Order getOrderDetails(GetOrderDetailsCommand command) {
        OrderId orderId = new OrderId(command.orderId());
        return loadOrderPort.loadOrder(orderId)
                .orElseThrow(() -> new OrderNotFoundException("Order not found: " + orderId));
    }
}
