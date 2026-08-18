package be.kdg.prog6.project.ordermanagement.adapter.in.mapper;

import be.kdg.prog6.project.ordermanagement.adapter.in.response.OrderDTO;
import be.kdg.prog6.project.ordermanagement.domain.Order;
import be.kdg.prog6.project.ordermanagement.domain.OrderItem;
import be.kdg.prog6.project.ordermanagement.domain.valueobjects.Money;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class OrderDtoMapper {

    public OrderDTO toDto(Order order) {
        return new OrderDTO(
                order.getOrderId().id().toString(),
                order.getRestaurantId().restaurant_id().toString(),
                mapCustomer(order),
                mapDeliveryAddress(order),
                mapItems(order.getItems()),
                order.getTotalAmount().amount(), // derived, correct
                order.getState().name(),
                order.getRejectionReason(),
                order.getPlacedAt(),
                order.getDecisionDeadline(),
                order.getAcceptedAt(),
                order.getReadyAt(),
                order.getPickedUpAt(),
                order.getDeliveredAt(),
                mapCourierLocation(order)
        );
    }

    private OrderDTO.CustomerDto mapCustomer(Order order) {
        return new OrderDTO.CustomerDto(
                order.getCustomer().name(),
                order.getCustomer().email()
        );
    }

    private OrderDTO.DeliveryAddressDto mapDeliveryAddress(Order order) {
        var a = order.getDeliveryAddress();
        return new OrderDTO.DeliveryAddressDto(
                a.street(),
                a.number(),
                a.postalCode(),
                a.city(),
                a.country(),
                a.latitude(),
                a.longitude()
        );
    }

    private List<OrderDTO.OrderItemDto> mapItems(List<OrderItem> items) {
        return items.stream()
                .map(this::mapItem)
                .collect(Collectors.toList());
    }

    private OrderDTO.OrderItemDto mapItem(OrderItem item) {
        return new OrderDTO.OrderItemDto(
                item.getDishId().dish_id().toString(),
                item.getDishName(),
                item.getPriceAtOrder().amount(),
                item.getQuantity(),
                item.getTotalPrice().amount()
        );
    }

    private OrderDTO.CoordinatesDto mapCourierLocation(Order order) {
        if (order.getCurrentCourierLocation() == null) {
            return null;
        }
        return new OrderDTO.CoordinatesDto(
                order.getCurrentCourierLocation().latitude(),
                order.getCurrentCourierLocation().longitude()
        );
    }
}

