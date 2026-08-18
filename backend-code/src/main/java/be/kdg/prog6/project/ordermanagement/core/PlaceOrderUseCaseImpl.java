package be.kdg.prog6.project.ordermanagement.core;

import be.kdg.prog6.project.identitymanagement.domain.Customer;
import be.kdg.prog6.project.ordermanagement.domain.Coordinates;
import be.kdg.prog6.project.ordermanagement.domain.Order;
import be.kdg.prog6.project.ordermanagement.domain.OrderId;
import be.kdg.prog6.project.ordermanagement.domain.OrderItem;
import be.kdg.prog6.project.ordermanagement.domain.valueobjects.DeliveryAddress;
import be.kdg.prog6.project.ordermanagement.domain.valueobjects.Money;
import be.kdg.prog6.project.ordermanagement.port.in.command.PlaceOrderCommand;
import be.kdg.prog6.project.ordermanagement.port.in.usecases.PlaceOrderUseCase;
import be.kdg.prog6.project.ordermanagement.port.out.SaveOrderPort;
import be.kdg.prog6.project.ordermanagement.port.out.SendOrderConfirmationEmailPort;
import be.kdg.prog6.project.paymentmanagement.domain.PaymentSessionStripe;
import be.kdg.prog6.project.paymentmanagement.port.out.CreatePaymentSessionPort;
import be.kdg.prog6.project.restaurantmanagement.domain.Dish;
import be.kdg.prog6.project.restaurantmanagement.domain.DishId;
import be.kdg.prog6.project.restaurantmanagement.domain.Restaurant;
import be.kdg.prog6.project.restaurantmanagement.domain.RestaurantId;
import be.kdg.prog6.project.restaurantmanagement.domain.valueobjects.DishStatus;
import be.kdg.prog6.project.restaurantmanagement.port.out.LoadRestaurantPort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class PlaceOrderUseCaseImpl implements PlaceOrderUseCase {

    private final LoadRestaurantPort loadRestaurantPort;
    private final List<SaveOrderPort> saveOrderPorts;
    private final CreatePaymentSessionPort createPaymentSessionPort;
    private final SendOrderConfirmationEmailPort sendOrderEmailPort;

    public PlaceOrderUseCaseImpl(LoadRestaurantPort loadRestaurantPort, List<SaveOrderPort> saveOrderPorts, CreatePaymentSessionPort createPaymentSessionPort, SendOrderConfirmationEmailPort sendOrderEmailPort) {
        this.loadRestaurantPort = loadRestaurantPort;
        this.saveOrderPorts = saveOrderPorts;
        this.createPaymentSessionPort = createPaymentSessionPort;
        this.sendOrderEmailPort = sendOrderEmailPort;
    }

    @Override
    @Transactional
    public PaymentSessionStripe placeOrder(PlaceOrderCommand command) {
        RestaurantId restaurantId = new RestaurantId(command.restaurantId());

        Restaurant restaurant = loadRestaurantPort.loadByRestaurantId(restaurantId)
                .orElseThrow(() -> new IllegalArgumentException("Restaurant not found"));

        if (!restaurant.isOpenNow()) {
            throw new IllegalStateException("Restaurant is currently closed");
        }

        List<OrderItem> orderItems = new ArrayList<>();


        for (PlaceOrderCommand.OrderItemDto itemDto : command.items()) {
            DishId dishId = new DishId(UUID.fromString(itemDto.dishId()));
            Dish dish = restaurant.getDishes().stream()
                    .filter(d -> d.getDishId().equals(dishId))
                    .findFirst()
                    .orElseThrow(() -> new IllegalArgumentException("Dish not found: " + itemDto.dishId()));

            if (dish.getState() != DishStatus.PUBLISHED || dish.isOutOfStock()) {
                throw new IllegalStateException("Dish not available for order: " + dish.getName());
            }

            OrderItem orderItem = new OrderItem(
                    dishId,
                    dish.getName(),
                    Money.of(dish.getPrice()),
                    itemDto.quantity()
            );

            orderItems.add(orderItem);

        }

        Customer customer = new Customer(
                command.customerName(),
                command.customerEmail()
        );
        DeliveryAddress deliveryAddress = new DeliveryAddress(
                command.deliveryStreet(),
                command.deliveryNumber(),
                command.deliveryPostalCode(),
                command.deliveryCity(),
                command.deliveryCountry(),
                command.deliveryLatitude(),
                command.deliveryLongitude()
        );

        Coordinates restaurantCoords = restaurant.getAddress().toCoordinates();

        Order order = new Order(
                new OrderId(),
                restaurantId,
                customer,
                deliveryAddress,
                restaurantCoords,
                orderItems
        );


        saveOrderPorts.forEach(port -> port.saveOrder(order));
        sendOrderEmailPort.sendOrderConfirmationEmail(order);

        return createPaymentSessionPort.createCheckoutSession(order);
    }
}