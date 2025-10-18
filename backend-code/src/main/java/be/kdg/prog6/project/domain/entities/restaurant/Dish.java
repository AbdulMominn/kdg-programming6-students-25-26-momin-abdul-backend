package be.kdg.prog6.project.domain.entities.restaurant;

import be.kdg.prog6.project.domain.entities.Ids.DishId;
import be.kdg.prog6.project.domain.valueobjects.DishStatus;
import be.kdg.prog6.project.domain.valueobjects.DishType;
import be.kdg.prog6.project.domain.valueobjects.FoodTags;

import java.util.UUID;

public class Dish {

    private DishId dishId;
    private String name;
    private DishType dishType;
    private FoodTags foodTags;
    private double price;
    private String pictureUrl;
    private DishStatus state;

    public Dish() {
    }

    public Dish(DishId dishId, String name, DishType dishType, FoodTags foodTags, double price, String pictureUrl, DishStatus state) {
        this.dishId = dishId;
        this.name = name;
        this.dishType = dishType;
        this.foodTags = foodTags;
        this.price = price;
        this.pictureUrl = pictureUrl;
        this.state = state;
    }

    public DishId getDishId() {
        return dishId;
    }

    public String getName() {
        return name;
    }

    public DishType getDishType() {
        return dishType;
    }

    public FoodTags getFoodTags() {
        return foodTags;
    }

    public double getPrice() {
        return price;
    }

    public String getPictureUrl() {
        return pictureUrl;
    }

    public DishStatus getState() {
        return state;
    }
}
