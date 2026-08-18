package be.kdg.prog6.project.ordermanagement.adapter;

import be.kdg.prog6.project.ordermanagement.adapter.in.mapper.OrderDtoMapper;
import be.kdg.prog6.project.ordermanagement.adapter.in.request.PlaceOrderRequest;
import be.kdg.prog6.project.ordermanagement.adapter.in.response.PaymentSessionStripeDTO;
import be.kdg.prog6.project.ordermanagement.domain.Order;
import be.kdg.prog6.project.ordermanagement.port.in.command.GetOrderDetailsCommand;
import be.kdg.prog6.project.ordermanagement.port.in.command.PlaceOrderCommand;
import be.kdg.prog6.project.ordermanagement.port.in.usecases.GetOrderDetailsUseCase;
import be.kdg.prog6.project.ordermanagement.port.in.usecases.PlaceOrderUseCase;
import be.kdg.prog6.project.ordermanagement.adapter.in.response.OrderDTO;
import be.kdg.prog6.project.paymentmanagement.domain.PaymentSessionStripe;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final PlaceOrderUseCase placeOrderUseCase;
    private final GetOrderDetailsUseCase getOrderDetailsUseCase;
    private final OrderDtoMapper dtoMapper;

    public OrderController(PlaceOrderUseCase placeOrderUseCase, GetOrderDetailsUseCase getOrderDetailsUseCase, OrderDtoMapper dtoMapper) {
        this.placeOrderUseCase = placeOrderUseCase;
        this.getOrderDetailsUseCase = getOrderDetailsUseCase;
        this.dtoMapper = dtoMapper;
    }

    @PostMapping
    public ResponseEntity<PaymentSessionStripeDTO> placeOrder(
            @Valid @RequestBody PlaceOrderRequest request
    ) {

        List<PlaceOrderCommand.OrderItemDto> items =
                request.items().stream()
                        .map(item -> new PlaceOrderCommand.OrderItemDto(
                                item.dishId(),
                                item.quantity()
                        ))
                        .toList();


        PlaceOrderCommand command = new PlaceOrderCommand(
                UUID.fromString(request.restaurantId()),
                request.customerName(),
                request.customerEmail(),
                request.deliveryStreet(),
                request.deliveryNumber(),
                request.deliveryPostalCode(),
                request.deliveryCity(),
                request.deliveryCountry(),
                request.deliveryLatitude(),
                request.deliveryLongitude(),
                items
        );

        PaymentSessionStripe session = placeOrderUseCase.placeOrder(command);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new PaymentSessionStripeDTO(
                        session.orderId().id().toString(),
                        session.sessionId(),
                        session.checkoutUrl()
                ));
    }

    @GetMapping("/{orderId}")
    public ResponseEntity<OrderDTO> getOrder(@PathVariable UUID orderId) {

        GetOrderDetailsCommand command = new GetOrderDetailsCommand(orderId);

        Order order = getOrderDetailsUseCase.getOrderDetails(command);

        return ResponseEntity.ok(dtoMapper.toDto(order));
    }

}
