package be.kdg.prog6.project.restaurantmanagement.domain;

import be.kdg.prog6.project.restaurantmanagement.domain.valueobjects.DishStatus;
import be.kdg.prog6.project.restaurantmanagement.domain.valueobjects.DishType;
import be.kdg.prog6.project.restaurantmanagement.domain.valueobjects.FoodTags;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Dish {

    private DishId dishId;
    private String name;
    private DishType dishType;
    private Set<FoodTags> foodTags;
    private double price;
    private String pictureUrl;
    private DishStatus state;
    private boolean outOfStock = false;



    private String draftName;
    private DishType draftType;
    private Set<FoodTags> draftFoodTags;
    private double draftPrice;
    private String draftPictureUrl;

    private boolean hasPendingChanges = false;


    public Dish() {
    }

    // Draft-only constructor
    public Dish(String draftName, DishType draftType, Set<FoodTags> draftFoodTags, double draftPrice, String draftPictureUrl) {
        this.dishId = DishId.create();
        this.name = null;
        this.dishType = null;
        this.foodTags = new HashSet<>();
        this.price = 0.0;
        this.pictureUrl = null;
        this.state = DishStatus.DRAFT;
        this.outOfStock = false;
        this.draftName = draftName;
        this.draftType = draftType;
        this.draftFoodTags = draftFoodTags;
        this.draftPrice = draftPrice;
        this.draftPictureUrl = draftPictureUrl;
        this.hasPendingChanges = false;
    }


    public Dish(String name, DishType dishType, Set<FoodTags> foodTags, double price, String pictureUrl, DishStatus state) {
        this.dishId = DishId.create();
        this.name = name;
        this.dishType = dishType;
        this.foodTags = foodTags;
        this.price = price;
        this.pictureUrl = pictureUrl;
        this.state = state;
    }

    public Dish(DishId dishId, String name, DishType dishType, Set<FoodTags> foodTags, double price, String pictureUrl, DishStatus state) {
        this.dishId = dishId;
        this.name = name;
        this.dishType = dishType;
        this.foodTags = foodTags;
        this.price = price;
        this.pictureUrl = pictureUrl;
        this.state = state;
    }

    public Dish(DishId dishId, String name, DishType dishType, Set<FoodTags> foodTags, double price, String pictureUrl, DishStatus state, boolean outOfStock) {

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

    public Set<FoodTags> getFoodTags() {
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

    public void editAsDraft(String name, double price, DishType type, Set<FoodTags> tags, String picture) {
        this.draftName = name;
        this.draftPrice = price;
        this.draftType = type;
        this.draftFoodTags = new HashSet<>(tags);
        this.draftPictureUrl = picture;
        this.hasPendingChanges = true;
    }

    public void publish() {
        validateDraftCompleteness();
        this.name = this.draftName;
        this.price = this.draftPrice;
        this.dishType = this.draftType;
        this.foodTags = new HashSet<>(this.draftFoodTags);
        this.pictureUrl = this.draftPictureUrl;
        this.state = DishStatus.PUBLISHED;
        this.hasPendingChanges = false;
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

    public void publishAllDrafts(List<Dish> dishes) {
        for (Dish dish : dishes) {
            if (dish.getState() != DishStatus.PUBLISHED && dish.isHasPendingChanges()) {
                dish.publish();
            }
        }
    }


    private void validateDraftCompleteness() {
        if (draftName == null || draftName.isBlank()) throw new IllegalStateException("Dish name missing");
        if (draftPrice <= 0) throw new IllegalStateException("Dish price must be positive");
        if (draftType == null) throw new IllegalStateException("Dish type missing");
        if (draftPictureUrl == null || draftPictureUrl.isBlank()) throw new IllegalStateException("Picture URL missing");
    }



    public void setDishId(DishId dishId) {
        this.dishId = dishId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDishType(DishType dishType) {
        this.dishType = dishType;
    }

    public void setFoodTags(Set<FoodTags> foodTags) {
        this.foodTags = foodTags;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setPictureUrl(String pictureUrl) {
        this.pictureUrl = pictureUrl;
    }

    public void setState(DishStatus state) {
        this.state = state;
    }

    public void setOutOfStock(boolean outOfStock) {
        this.outOfStock = outOfStock;
    }

    public String getDraftName() {
        return draftName;
    }

    public void setDraftName(String draftName) {
        this.draftName = draftName;
    }

    public DishType getDraftType() {
        return draftType;
    }

    public void setDraftType(DishType draftType) {
        this.draftType = draftType;
    }

    public Set<FoodTags> getDraftFoodTags() {
        return draftFoodTags;
    }

    public void setDraftFoodTags(Set<FoodTags> draftFoodTags) {
        this.draftFoodTags = draftFoodTags;
    }

    public double getDraftPrice() {
        return draftPrice;
    }

    public void setDraftPrice(double draftPrice) {
        this.draftPrice = draftPrice;
    }

    public String getDraftPictureUrl() {
        return draftPictureUrl;
    }

    public void setDraftPictureUrl(String draftPictureUrl) {
        this.draftPictureUrl = draftPictureUrl;
    }

    public boolean isHasPendingChanges() {
        return hasPendingChanges;
    }


    public void setHasPendingChanges(boolean hasPendingChanges) {
        this.hasPendingChanges = hasPendingChanges;
    }

}
