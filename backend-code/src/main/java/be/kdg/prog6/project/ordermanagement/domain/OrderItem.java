package be.kdg.prog6.project.ordermanagement.domain;
import be.kdg.prog6.project.ordermanagement.domain.valueobjects.Money;
import be.kdg.prog6.project.restaurantmanagement.domain.DishId;


public class OrderItem {
    private final DishId dishId;
    private final String dishName;
    private final Money priceAtOrder;
    private final int quantity;

    public OrderItem(DishId dishId, String dishName, Money priceAtOrder, int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive");
        }
        this.dishId = dishId;
        this.dishName = dishName;
        this.priceAtOrder = priceAtOrder;
        this.quantity = quantity;
    }

    public Money getTotalPrice() {
        return priceAtOrder.multiply(quantity);
    }

    public DishId getDishId() { return dishId; }
    public String getDishName() { return dishName; }
    public Money getPriceAtOrder() { return priceAtOrder; }
    public int getQuantity() { return quantity; }
}

