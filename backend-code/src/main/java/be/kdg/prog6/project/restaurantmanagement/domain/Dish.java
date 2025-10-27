package be.kdg.prog6.project.restaurantmanagement.domain;

import be.kdg.prog6.project.restaurantmanagement.domain.valueobjects.DishStatus;
import be.kdg.prog6.project.restaurantmanagement.domain.valueobjects.DishType;
import be.kdg.prog6.project.restaurantmanagement.domain.valueobjects.FoodTags;

public class Dish {

    private DishId dishId;
    private String name;
    private DishType dishType;
    private FoodTags foodTags;
    private double price;
    private String pictureUrl;
    private DishStatus state;
    private boolean outOfStock = false;

    public Dish() {
    }

    public Dish(String name, DishType dishType, FoodTags foodTags, double price, String pictureUrl, DishStatus state) {
        this.dishId = DishId.create();
        this.name = name;
        this.dishType = dishType;
        this.foodTags = foodTags;
        this.price = price;
        this.pictureUrl = pictureUrl;
        this.state = state;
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

    public Dish(DishId dishId, String name, DishType dishType, FoodTags foodTags, double price, String pictureUrl, DishStatus state, boolean outOfStock) {

        this.dishId = dishId;
        this.name = name;
        this.dishType = dishType;
        this.foodTags = foodTags;
        this.price = price;
        this.pictureUrl = pictureUrl;
        this.state = state;
        this.outOfStock = outOfStock;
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

    public boolean isOutOfStock() {
        return outOfStock;
    }

    public void editAsDraft(String name, double price, DishType type, FoodTags tags, String picture) {
        if (state == DishStatus.PUBLISHED) {
            this.state = DishStatus.DRAFT;
        }
        this.name = name;
        this.price = price;
        this.dishType = type;
        this.foodTags = tags;
        this.pictureUrl = picture;
    }


    public void publish() {
        if (state == DishStatus.PUBLISHED) {
            throw new IllegalStateException("Dish is already published");
        }
        validateCompleteness();
        this.state = DishStatus.PUBLISHED;
    }


    public void unpublish() {
        if (state != DishStatus.PUBLISHED) {
            throw new IllegalStateException("Only published dishes can be unpublished");
        }
        this.state = DishStatus.DRAFT;
    }

    public void markOutOfStock() {
        if (outOfStock) throw new IllegalStateException("Dish already marked as out of stock");
        this.outOfStock = true;
    }

    public void markBackInStock() {
        if (!outOfStock) throw new IllegalStateException("Dish is already in stock");
        this.outOfStock = false;
    }



    private void validateCompleteness() {
        if (name == null || name.isBlank()) throw new IllegalStateException("Dish name missing");
        if (price <= 0) throw new IllegalStateException("Dish price must be positive");
        if (dishType == null) throw new IllegalStateException("Dish type missing");
        if (pictureUrl == null || pictureUrl.isBlank()) throw new IllegalStateException("Picture URL missing");
    }



}
