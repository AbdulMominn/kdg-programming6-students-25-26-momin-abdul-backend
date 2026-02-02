package be.kdg.prog6.project.restaurantmanagement.adapter.out;

import be.kdg.prog6.project.restaurantmanagement.domain.valueobjects.DishStatus;
import be.kdg.prog6.project.restaurantmanagement.domain.valueobjects.DishType;
import be.kdg.prog6.project.restaurantmanagement.domain.valueobjects.FoodTags;
import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Entity
public class DishJpaEntity {
    @Id
    private UUID dishId;

    //published attributes
    @Column(unique = true, nullable = true)
    private String name;
    @Column(nullable = true)
    private double price;

    @Enumerated(EnumType.STRING)
    private DishType dishType;

    @Enumerated(EnumType.STRING)
    private DishStatus state;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "published_dish_tags", joinColumns = @JoinColumn(name = "dish_id"))
    @Enumerated(EnumType.STRING)
    @Column(name = "food_tags")
    private Set<FoodTags> tags = new HashSet<>();

    @Column(name="picture_url", length=2048)
    private String pictureUrl;

    private boolean outOfStock = false;

    @ManyToOne
    @JoinColumn(name="restaurant_id")
    private RestaurantJpaEntity restaurant;

    // Draft fields
    @Column(name="draft_name")
    private String draftName;

    @Column(name="draft_price")
    private double draftPrice;

    @Enumerated(EnumType.STRING)
    @Column(name="draft_type")
    private DishType draftType;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "draft_dish_tags", joinColumns = @JoinColumn(name = "dish_id"))
    @Enumerated(EnumType.STRING)
    @Column(name = "draft_tags")
    private Set<FoodTags> draftTags = new HashSet<>();

    @Column(name="draft_picture_url", length=2048)
    private String draftPictureUrl;

    @Column(name="has_pending_changes")
    private boolean hasPendingChanges = false;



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

    public Set<FoodTags> getTags() {
        return tags;
    }

    public void setTags(Set<FoodTags> tags) {
        this.tags = tags;
    }

    public String getPictureUrl() {
        return pictureUrl;
    }

    public void setPictureUrl(String pictureUrl) {
        this.pictureUrl = pictureUrl;
    }

    public boolean isOutOfStock() {
        return outOfStock;
    }

    public void setOutOfStock(boolean outOfStock) {
        this.outOfStock = outOfStock;
    }

    public RestaurantJpaEntity getRestaurant() {
        return restaurant;
    }

    public void setRestaurant(RestaurantJpaEntity restaurant) {
        this.restaurant = restaurant;
    }

    public String getDraftName() {
        return draftName;
    }

    public void setDraftName(String draftName) {
        this.draftName = draftName;
    }

    public double getDraftPrice() {
        return draftPrice;
    }

    public void setDraftPrice(double draftPrice) {
        this.draftPrice = draftPrice;
    }

    public DishType getDraftType() {
        return draftType;
    }

    public void setDraftType(DishType draftType) {
        this.draftType = draftType;
    }

    public Set<FoodTags> getDraftTags() {
        return draftTags;
    }

    public void setDraftTags(Set<FoodTags> draftTags) {
        this.draftTags = draftTags;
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
