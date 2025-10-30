package be.kdg.prog6.project.restaurantmanagement.adapter.out;

import be.kdg.prog6.project.restaurantmanagement.domain.valueobjects.DishStatus;
import be.kdg.prog6.project.restaurantmanagement.domain.valueobjects.DishType;
import be.kdg.prog6.project.restaurantmanagement.domain.valueobjects.FoodTags;
import jakarta.persistence.*;

import java.util.UUID;

@Entity
public class DishJpaEntity {
    @Id
    private UUID dishId;

    @Column(unique = true, nullable = false)
    private String name;
    @Column(nullable = false)
    private double price;

    @Enumerated(EnumType.STRING)
    private DishType dishType;

    @Enumerated(EnumType.STRING)
    private DishStatus state;

    @Enumerated(EnumType.STRING)
    private FoodTags tag;

    @Column(name="picture_url", length=2048)
    private String pictureUrl;

    private boolean outOfStock = false;

    @ManyToOne
    @JoinColumn(name="restaurant_id")
    private RestaurantJpaEntity restaurant;


    public DishJpaEntity() {}


    public UUID getDishId() {
        return dishId;
    }

    public void setDishId(UUID dishId) {
        this.dishId = dishId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public DishType getDishType() {
        return dishType;
    }

    public void setDishType(DishType dishType) {
        this.dishType = dishType;
    }

    public DishStatus getState() {
        return state;
    }

    public void setState(DishStatus state) {
        this.state = state;
    }

    public FoodTags getTag() {
        return tag;
    }

    public void setTag(FoodTags tag) {
        this.tag = tag;
    }

    public String getPictureUrl() {
        return pictureUrl;
    }

    public void setPictureUrl(String pictureUrl) {
        this.pictureUrl = pictureUrl;
    }

    public RestaurantJpaEntity getRestaurant() {
        return restaurant;
    }

    public void setRestaurant(RestaurantJpaEntity restaurant) {
        this.restaurant = restaurant;
    }

    public boolean isOutOfStock() {
        return outOfStock;
    }

    public void setOutOfStock(boolean outOfStock) {
        this.outOfStock = outOfStock;
    }
}
