package be.kdg.prog6.project.ordermanagement.adapter.out;

import be.kdg.prog6.project.identitymanagement.domain.Customer;
import be.kdg.prog6.project.ordermanagement.domain.Coordinates;
import be.kdg.prog6.project.ordermanagement.domain.Order;
import be.kdg.prog6.project.ordermanagement.domain.OrderId;
import be.kdg.prog6.project.ordermanagement.domain.OrderItem;
import be.kdg.prog6.project.ordermanagement.domain.valueobjects.DeliveryAddress;
import be.kdg.prog6.project.ordermanagement.domain.valueobjects.Money;
import be.kdg.prog6.project.ordermanagement.domain.valueobjects.OrderState;
import be.kdg.prog6.project.ordermanagement.port.out.LoadOrderPort;
import be.kdg.prog6.project.ordermanagement.port.out.SaveOrderPort;
import be.kdg.prog6.project.restaurantmanagement.domain.DishId;
import be.kdg.prog6.project.restaurantmanagement.domain.RestaurantId;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
public class OrderJpaAdapter implements LoadOrderPort, SaveOrderPort {

    private final OrderJpaRepository orderRepository;

    public OrderJpaAdapter(OrderJpaRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @Override
    public Optional<Order> loadOrder(OrderId orderId) {
        return orderRepository.findById(orderId.id())
                .map(this::toDomain);
    }

    @Override
    public List<Order> loadOrdersByRestaurantAndState(RestaurantId restaurantId, OrderState state) {
        return orderRepository.findOrderJpaEntitiesByRestaurantIdAndState(restaurantId.restaurant_id(), state)
                .stream()
                .map(this::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<Order> loadOrdersByRestaurantAndStates(RestaurantId restaurantId, List<OrderState> states) {
        return orderRepository.findOrderJpaEntitiesByRestaurantIdAndStateIn(restaurantId.restaurant_id(), states)
                .stream()
                .map(this::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<Order> loadOverdueOrders() {
        return orderRepository.findOverdueOrders(LocalDateTime.now(ZoneOffset.UTC))
                .stream()
                .map(this::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public Order saveOrder(Order order) {
        OrderJpaEntity entity = orderRepository.findById(order.getOrderId().id())
                .orElseGet(OrderJpaEntity::new);

        toEntity(order, entity);
        orderRepository.save(entity);
        return order;
    }

    private Order toDomain(OrderJpaEntity entity) {
        Customer customer = new Customer(entity.getCustomerName(), entity.getCustomerEmail());

        DeliveryAddress deliveryAddress = new DeliveryAddress(
                entity.getDeliveryAddress().getStreet(),
                entity.getDeliveryAddress().getNumber(),
                entity.getDeliveryAddress().getPostalCode(),
                entity.getDeliveryAddress().getCity(),
                entity.getDeliveryAddress().getCountry(),
                entity.getDeliveryAddress().getLatitude(),
                entity.getDeliveryAddress().getLongitude()
        );


        Coordinates restaurantCoords = entity.getRestaurantLatitude() != null
                ? new Coordinates(entity.getRestaurantLatitude(), entity.getRestaurantLongitude())
                : null;

        Coordinates courierLocation = entity.getCurrentCourierLatitude() != null
                ? new Coordinates(entity.getCurrentCourierLatitude(), entity.getCurrentCourierLongitude())
                : null;

        List<OrderItem> items = entity.getItems().stream()
                .map(itemEntity -> new OrderItem(
                        new DishId(itemEntity.getDishId()),
                        itemEntity.getDishName(),
                        new Money(itemEntity.getPriceAtOrder()),
                        itemEntity.getQuantity()
                ))
                .collect(Collectors.toList());



        return Order.restore(
                new OrderId(entity.getId()),
                new RestaurantId(entity.getRestaurantId()),
                customer,
                deliveryAddress,
                restaurantCoords,
                items,
                new Money(entity.getTotalAmount()),
                entity.getPlacedAt(),
                entity.getDecisionDeadline(),
                entity.getState(),
                entity.getRejectionReason(),
                entity.getAcceptedAt(),
                entity.getReadyAt(),
                entity.getPickedUpAt(),
                entity.getDeliveredAt(),
                courierLocation
        );
    }

    private void toEntity(Order order, OrderJpaEntity entity) {
        entity.setId(order.getOrderId().id());
        entity.setRestaurantId(order.getRestaurantId().restaurant_id());
        entity.setCustomerName(order.getCustomer().name());
        entity.setCustomerEmail(order.getCustomer().email());

        JpaDeliveryAddress addr = new JpaDeliveryAddress(
                order.getDeliveryAddress().street(),
                order.getDeliveryAddress().number(),
                order.getDeliveryAddress().postalCode(),
                order.getDeliveryAddress().city(),
                order.getDeliveryAddress().country(),
                order.getDeliveryAddress().latitude(),
                order.getDeliveryAddress().longitude()
        );
        entity.setDeliveryAddress(addr);

        if (order.getRestaurantCoordinates() != null) {
            entity.setRestaurantLatitude(order.getRestaurantCoordinates().latitude());
            entity.setRestaurantLongitude(order.getRestaurantCoordinates().longitude());
        }

        entity.setState(order.getState());
        entity.setRejectionReason(order.getRejectionReason());
        entity.setPlacedAt(order.getPlacedAt());
        entity.setDecisionDeadline(order.getDecisionDeadline());
        entity.setAcceptedAt(order.getAcceptedAt());
        entity.setReadyAt(order.getReadyAt());
        entity.setPickedUpAt(order.getPickedUpAt());
        entity.setDeliveredAt(order.getDeliveredAt());
        entity.setTotalAmount(order.getTotalAmount().amount());

        if (order.getCurrentCourierLocation() != null) {
            entity.setCurrentCourierLatitude(order.getCurrentCourierLocation().latitude());
            entity.setCurrentCourierLongitude(order.getCurrentCourierLocation().longitude());
        }

        entity.getItems().clear();
        order.getItems().forEach(item -> {
            OrderItemJpaEntity itemEntity = new OrderItemJpaEntity();
            itemEntity.setOrder(entity);
            itemEntity.setDishId(item.getDishId().dish_id());
            itemEntity.setDishName(item.getDishName());
            itemEntity.setPriceAtOrder(item.getPriceAtOrder().amount());
            itemEntity.setQuantity(item.getQuantity());
            entity.getItems().add(itemEntity);
        });
    }

}
