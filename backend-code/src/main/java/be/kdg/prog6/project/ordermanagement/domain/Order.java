package be.kdg.prog6.project.ordermanagement.domain;

import be.kdg.prog6.project.common.events.*;
import be.kdg.prog6.project.identitymanagement.domain.Customer;
import be.kdg.prog6.project.ordermanagement.domain.exceptions.InvalidOrderStateException;
import be.kdg.prog6.project.ordermanagement.domain.valueobjects.DeliveryAddress;
import be.kdg.prog6.project.ordermanagement.domain.valueobjects.Money;
import be.kdg.prog6.project.ordermanagement.domain.valueobjects.OrderState;
import be.kdg.prog6.project.restaurantmanagement.domain.RestaurantId;

import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.List;

public class Order {

    private final OrderId orderId;
    private final RestaurantId restaurantId;
    private final Customer customer;
    private final DeliveryAddress deliveryAddress;
    private final Coordinates restaurantCoordinates;

    private final List<OrderItem> items;
    Money totalAmount;


    private final LocalDateTime placedAt;
    private final LocalDateTime decisionDeadline;

    private OrderState state;
    private String rejectionReason;
    private LocalDateTime acceptedAt;
    private LocalDateTime readyAt;
    private LocalDateTime pickedUpAt;
    private LocalDateTime deliveredAt;
    private Coordinates currentCourierLocation;

    private final List<DomainEvent> domainEvents = new ArrayList<>();


    public Order(
            OrderId orderId,
            RestaurantId restaurantId,
            Customer customer,
            DeliveryAddress deliveryAddress,
            Coordinates restaurantCoordinates,
            List<OrderItem> items
    ) {
        this.orderId = orderId;
        this.restaurantId = restaurantId;
        this.customer = customer;
        this.deliveryAddress = deliveryAddress;
        this.restaurantCoordinates = restaurantCoordinates;
        this.items = new ArrayList<>(items);
        this.placedAt = LocalDateTime.now(ZoneOffset.UTC);
        this.decisionDeadline = placedAt.plusMinutes(5);
        this.state = OrderState.PENDING_DECISION;

        this.totalAmount = calculateTotal(items);

        this.domainEvents.add(new OrderPlacedEvent(
                restaurantId.restaurant_id(),
                orderId.id(),
                customer.name(),
                totalAmount.amount()
        ));
    }



    public static Order restore(
            OrderId orderId,
            RestaurantId restaurantId,
            Customer customer,
            DeliveryAddress deliveryAddress,
            Coordinates restaurantCoordinates,
            List<OrderItem> items,
            Money totalAmount,
            LocalDateTime placedAt,
            LocalDateTime decisionDeadline,
            OrderState state,
            String rejectionReason,
            LocalDateTime acceptedAt,
            LocalDateTime readyAt,
            LocalDateTime pickedUpAt,
            LocalDateTime deliveredAt,
            Coordinates currentCourierLocation
    ) {
        Order order = new Order(
                orderId,
                restaurantId,
                customer,
                deliveryAddress,
                restaurantCoordinates,
                items,
                totalAmount,
                placedAt,
                decisionDeadline
        );

        order.state = state;
        order.rejectionReason = rejectionReason;
        order.acceptedAt = acceptedAt;
        order.readyAt = readyAt;
        order.pickedUpAt = pickedUpAt;
        order.deliveredAt = deliveredAt;
        order.currentCourierLocation = currentCourierLocation;

        order.domainEvents.clear();
        return order;
    }


    private Order(
            OrderId orderId,
            RestaurantId restaurantId,
            Customer customer,
            DeliveryAddress deliveryAddress,
            Coordinates restaurantCoordinates,
            List<OrderItem> items,
            Money totalAmount,
            LocalDateTime placedAt,
            LocalDateTime decisionDeadline
    ) {
        this.orderId = orderId;
        this.restaurantId = restaurantId;
        this.customer = customer;
        this.deliveryAddress = deliveryAddress;
        this.restaurantCoordinates = restaurantCoordinates;
        this.items = new ArrayList<>(items);
        this.totalAmount = totalAmount;
        this.placedAt = placedAt;
        this.decisionDeadline = decisionDeadline;
    }


    public void accept(Coordinates restaurantPickupCoordinates) {
        if (state != OrderState.PENDING_DECISION) {
            throw new InvalidOrderStateException(
                    "Order can only be accepted from PENDING_DECISION state"
            );
        }

        this.state = OrderState.ACCEPTED;
        this.acceptedAt = LocalDateTime.now(ZoneOffset.UTC);

        this.domainEvents.add(new OrderAcceptedEvent(
                restaurantId.restaurant_id(),
                orderId.id(),
                new OrderAcceptedEvent.AddressData(
                        restaurantCoordinates != null ? "Restaurant Street" : deliveryAddress.street(),
                        "1",
                        "0000",
                        "City"
                ),
                new OrderAcceptedEvent.CoordinatesData(
                        restaurantPickupCoordinates.latitude(),
                        restaurantPickupCoordinates.longitude()
                ),
                new OrderAcceptedEvent.AddressData(
                        deliveryAddress.street(),
                        deliveryAddress.number(),
                        deliveryAddress.postalCode(),
                        deliveryAddress.city()
                ),
                new OrderAcceptedEvent.CoordinatesData(
                        deliveryAddress.latitude(),
                        deliveryAddress.longitude()
                )
        ));
    }

    public void reject(String reason) {
        if (state != OrderState.PENDING_DECISION) {
            throw new InvalidOrderStateException(
                    "Order can only be rejected from PENDING_DECISION state"
            );
        }

        this.state = OrderState.REJECTED;
        this.rejectionReason = reason;

        this.domainEvents.add(new OrderRejectedEvent(
                restaurantId.restaurant_id(),
                orderId.id(),
                reason
        ));
    }

    public void autoDecline() {
        if (isDecisionOverdue()) {
            reject("Automatically declined - no response within 5 minutes");
        }
    }

    public void markReady() {
        if (state != OrderState.ACCEPTED) {
            throw new InvalidOrderStateException(
                    "Order must be ACCEPTED to mark as ready"
            );
        }

        this.state = OrderState.READY_FOR_PICKUP;
        this.readyAt = LocalDateTime.now(ZoneOffset.UTC);

        this.domainEvents.add(new OrderReadyForPickupEvent(
                restaurantId.restaurant_id(),
                orderId.id()
        ));
    }

    public void markPickedUp() {
        if (state != OrderState.READY_FOR_PICKUP) {
            throw new InvalidOrderStateException("Order must be READY_FOR_PICKUP to mark as picked up");
        }

        this.state = OrderState.PICKED_UP;
        this.pickedUpAt = LocalDateTime.now(ZoneOffset.UTC);
    }

    public void markDelivered() {
        if (state != OrderState.PICKED_UP) {
            throw new InvalidOrderStateException(
                    "Order must be PICKED_UP to mark as delivered"
            );
        }

        this.state = OrderState.DELIVERED;
        this.deliveredAt = LocalDateTime.now(ZoneOffset.UTC);
    }

    public void updateCourierLocation(Coordinates location) {
        if (state == OrderState.PICKED_UP) {
            this.currentCourierLocation = location;
        }
    }

    public boolean isDecisionOverdue() {
        return state == OrderState.PENDING_DECISION &&
                LocalDateTime.now(ZoneOffset.UTC).isAfter(decisionDeadline);
    }

    private Money calculateTotal(List<OrderItem> items) {
        Money total = Money.zero();
        for (OrderItem item : items) {
            total = total.add(item.getTotalPrice());
        }
        return total;
    }


    public List<DomainEvent> getDomainEvents() {
        return new ArrayList<>(domainEvents);
    }

    public void clearDomainEvents() {
        domainEvents.clear();
    }

    public Money getTotalAmount() {
        return totalAmount;
    }

    public OrderId getOrderId() {
        return orderId;
    }

    public RestaurantId getRestaurantId() {
        return restaurantId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public DeliveryAddress getDeliveryAddress() {
        return deliveryAddress;
    }

    public Coordinates getRestaurantCoordinates() {
        return restaurantCoordinates;
    }

    public List<OrderItem> getItems() {
        return items;
    }

    public LocalDateTime getPlacedAt() {
        return placedAt;
    }

    public LocalDateTime getDecisionDeadline() {
        return decisionDeadline;
    }

    public OrderState getState() {
        return state;
    }

    public String getRejectionReason() {
        return rejectionReason;
    }

    public LocalDateTime getAcceptedAt() {
        return acceptedAt;
    }

    public LocalDateTime getReadyAt() {
        return readyAt;
    }

    public LocalDateTime getPickedUpAt() {
        return pickedUpAt;
    }

    public LocalDateTime getDeliveredAt() {
        return deliveredAt;
    }

    public Coordinates getCurrentCourierLocation() {
        return currentCourierLocation;
    }

}
