package be.kdg.prog6.project.ordermanagement.adapter;


import be.kdg.prog6.project.ordermanagement.adapter.in.mapper.OrderDtoMapper;
import be.kdg.prog6.project.ordermanagement.adapter.in.request.RejectOrderRequest;
import be.kdg.prog6.project.ordermanagement.adapter.in.response.OrderDTO;
import be.kdg.prog6.project.ordermanagement.domain.Order;
import be.kdg.prog6.project.ordermanagement.port.in.command.AcceptOrderCommand;
import be.kdg.prog6.project.ordermanagement.port.in.command.GetRestaurantOrdersCommand;
import be.kdg.prog6.project.ordermanagement.port.in.command.MarkOrderReadyCommand;
import be.kdg.prog6.project.ordermanagement.port.in.command.RejectOrderCommand;
import be.kdg.prog6.project.ordermanagement.port.in.usecases.AcceptOrderUseCase;
import be.kdg.prog6.project.ordermanagement.port.in.usecases.GetRestaurantOrdersUseCase;
import be.kdg.prog6.project.ordermanagement.port.in.usecases.MarkOrderReadyUseCase;
import be.kdg.prog6.project.ordermanagement.port.in.usecases.RejectOrderUseCase;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/restaurants/{restaurantId}/orders")
public class RestaurantOrderController {

    private final AcceptOrderUseCase acceptOrderUseCase;
    private final RejectOrderUseCase rejectOrderUseCase;
    private final MarkOrderReadyUseCase markOrderReadyUseCase;
    private final GetRestaurantOrdersUseCase getRestaurantOrdersUseCase;
    private final OrderDtoMapper dtoMapper;

    public RestaurantOrderController(
            AcceptOrderUseCase acceptOrderUseCase,
            RejectOrderUseCase rejectOrderUseCase,
            MarkOrderReadyUseCase markOrderReadyUseCase,
            GetRestaurantOrdersUseCase getRestaurantOrdersUseCase,
            OrderDtoMapper dtoMapper
    ) {
        this.acceptOrderUseCase = acceptOrderUseCase;
        this.rejectOrderUseCase = rejectOrderUseCase;
        this.markOrderReadyUseCase = markOrderReadyUseCase;
        this.getRestaurantOrdersUseCase = getRestaurantOrdersUseCase;
        this.dtoMapper = dtoMapper;
    }

    @GetMapping("/pending")
    @PreAuthorize("hasAuthority('owner')")
    public ResponseEntity<List<OrderDTO>> getPendingOrders(@PathVariable UUID restaurantId) {
        GetRestaurantOrdersCommand command = new GetRestaurantOrdersCommand(restaurantId);
        List<Order> orders = getRestaurantOrdersUseCase.getPendingOrders(command);
        return ResponseEntity.ok(
                orders.stream()
                        .map(dtoMapper::toDto)
                        .collect(Collectors.toList())
        );
    }

    @GetMapping("/active")
    @PreAuthorize("hasAuthority('owner')")
    public ResponseEntity<List<OrderDTO>> getActiveOrders(@PathVariable UUID restaurantId) {
        GetRestaurantOrdersCommand command = new GetRestaurantOrdersCommand(restaurantId);
        List<Order> orders = getRestaurantOrdersUseCase.getActiveOrders(command);
        return ResponseEntity.ok(
                orders.stream()
                        .map(dtoMapper::toDto)
                        .collect(Collectors.toList())
        );
    }

    @PostMapping("/{orderId}/accept")
    @PreAuthorize("hasAuthority('owner')")
    public ResponseEntity<Void> acceptOrder(
            @PathVariable UUID restaurantId,
            @PathVariable UUID orderId
    ) {
        AcceptOrderCommand command = new AcceptOrderCommand(
                restaurantId,
                orderId
        );
        acceptOrderUseCase.acceptOrder(command);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/{orderId}/reject")
    @PreAuthorize("hasAuthority('owner')")
    public ResponseEntity<Void> rejectOrder(
            @PathVariable UUID restaurantId,
            @PathVariable UUID orderId,
            @Valid @RequestBody RejectOrderRequest request
    ) {
        RejectOrderCommand command = new RejectOrderCommand(
                restaurantId,
                orderId,
                request.reason()
        );
        rejectOrderUseCase.rejectOrder(command);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/{orderId}/mark-ready")
    @PreAuthorize("hasAuthority('owner')")
    public ResponseEntity<Void> markOrderReady(
            @PathVariable UUID restaurantId,
            @PathVariable UUID orderId
    ) {
        MarkOrderReadyCommand command = new MarkOrderReadyCommand(
                restaurantId,
                orderId
        );
        markOrderReadyUseCase.markOrderReady(command);
        return ResponseEntity.ok().build();
    }
}

