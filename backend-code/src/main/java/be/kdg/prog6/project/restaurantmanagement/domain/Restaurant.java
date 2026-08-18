package be.kdg.prog6.project.restaurantmanagement.domain;

import be.kdg.prog6.project.common.events.*;
import be.kdg.prog6.project.pricemanagement.domain.PriceRange;
import be.kdg.prog6.project.restaurantmanagement.domain.valueobjects.*;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class Restaurant {

    private final RestaurantId id;
    private final String name;
    private final OwnerId ownerId;
    private final Address address;
    private final String email;
    private final List<String> picturesUrl;
    private final CuisineType cuisineType;
    private final int preparation_time;
    private OpeningHours openingHours;
    private final List<DomainEvent> domainEvents = new ArrayList<>();
    private final List<Dish> dishes = new ArrayList<>();
    private static final int MAX_PUBLISHED_DISHES = 10;
    private boolean manuallyClosed;
    private boolean manuallyOpen;




    public Restaurant(String name, OwnerId ownerId, Address address, String email,
                      List<String> picturesUrl, CuisineType cuisineType, int preparation_time,
                      OpeningHours openingHours) {
        this.id = RestaurantId.create();
        this.name = name;
        this.ownerId = ownerId;
        this.address = address;
        this.email = email;
        this.picturesUrl = picturesUrl;
        this.cuisineType = cuisineType;
        this.preparation_time = preparation_time;
        this.openingHours = openingHours;
        domainEvents.add(new RestaurantCreatedEvent(ownerId.owner_id(), id.restaurant_id(), name, address, email, picturesUrl, cuisineType, preparation_time, openingHours));
    }

    public Restaurant(RestaurantId restaurantId, OwnerId ownerId, String name, Address address,
                      String email, List<String> picturesUrl, CuisineType cuisineType, int preparationTime,
                      List<Dish> initialDishes) {
        this.id = restaurantId;
        this.ownerId = ownerId;
        this.name = name;
        this.address = address;
        this.email = email;
        this.picturesUrl = picturesUrl;
        this.cuisineType = cuisineType;
        this.preparation_time = preparationTime;
        this.openingHours = new OpeningHours();
        if (initialDishes != null) {
            this.dishes.addAll(initialDishes);
        }
    }

    public static Restaurant createRestaurantForOwner(OwnerId ownerId, String name, Address address, String email, List<String> picturesUrl, CuisineType cuisineType, int preparationTime, OpeningHours openingHours) {
        return new Restaurant(name, ownerId, address, email, picturesUrl, cuisineType, preparationTime, openingHours);
    }

    public RestaurantId getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public OwnerId getOwnerId() {
        return ownerId;
    }

    public Address getAddress() {
        return address;
    }

    public String getEmail() {
        return email;
    }

    public List<String> getPicturesUrl() {
        return picturesUrl;
    }

    public CuisineType getCuisineType() {
        return cuisineType;
    }

    public int getPreparation_time() {
        return preparation_time;
    }

    public OpeningHours getOpeningHours() {
        return openingHours;
    }

    public List<DomainEvent> getDomainEvents() {
        return domainEvents;
    }

    public List<Dish> getDishes() {
        return List.copyOf(dishes);
    }



    public void setOpeningHours(OpeningHours openingHours) {
        this.openingHours = openingHours;
    }

    public void addDish(Dish dish) {
        if (dish == null) throw new IllegalArgumentException("Dish cannot be null");

        long publishedCount = dishes.stream()
                .filter(d -> d.getState() == DishStatus.PUBLISHED)
                .count();

        if (dish.getState() == DishStatus.PUBLISHED && publishedCount >= MAX_PUBLISHED_DISHES) {
            throw new IllegalStateException("Cannot publish more than " + MAX_PUBLISHED_DISHES + " dishes");
        }

        dishes.add(dish);
    }

    public void editDish(DishId dishId, String name, double price,
                         DishType type, Set<FoodTags> tags, String picture) {
        Dish dish = findDishOrThrow(dishId);
        dish.editAsDraft(name, price, type, tags, picture);
        domainEvents.add(new DishEditedEvent(this.id.restaurant_id(), dishId.dish_id(), name, price));
    }

    public void publishDish(DishId dishId) {
        Dish dish = findDishOrThrow(dishId);
        long publishedCount = dishes.stream().filter(d -> d.getState() == DishStatus.PUBLISHED).count();

        if (publishedCount >= MAX_PUBLISHED_DISHES) {
            throw new IllegalStateException("Cannot publish more than " + MAX_PUBLISHED_DISHES + " dishes");
        }
        dish.publish();
        domainEvents.add(new DishPublishedEvent(this.id.restaurant_id(), dishId.dish_id()));
    }

    public int publishAllPendingDishes() {
        List<Dish> pending = dishes.stream()
                .filter(Dish::isHasPendingChanges)
                .toList();
        int published = 0;
        for (Dish dish : pending) {
            long publishedCount = dishes.stream()
                    .filter(d -> d.getState() == DishStatus.PUBLISHED)
                    .count();
            if (publishedCount >= MAX_PUBLISHED_DISHES) break;
            dish.publish();
            domainEvents.add(new DishPublishedEvent(this.id.restaurant_id(), dish.getDishId().dish_id()));
            published++;
        }
        return published;
    }

    public void unpublishDish(DishId dishId) {
        Dish dish = findDishOrThrow(dishId);
        dish.unpublish();
        domainEvents.add(new DishUnpublishedEvent(this.id.restaurant_id(), dishId.dish_id()));
    }

    private Dish findDishOrThrow(DishId dishId) {
        return dishes.stream()
                .filter(d -> d.getDishId().equals(dishId))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Dish not found: " + dishId));
    }

    public boolean canPublishMore() {
        return dishes.stream().filter(d -> d.getState() == DishStatus.PUBLISHED).count() < MAX_PUBLISHED_DISHES;
    }


    public void markDishOutOfStock(DishId dishId) {
        Dish dish = findDishOrThrow(dishId);
        dish.markOutOfStock();
        domainEvents.add(new DishEditedEvent(this.id.restaurant_id(), dishId.dish_id(), dish.getName(), dish.getPrice()));
    }

    public void markDishBackInStock(DishId dishId) {
        Dish dish = findDishOrThrow(dishId);
        dish.markBackInStock();
        domainEvents.add(new DishEditedEvent(this.id.restaurant_id(), dishId.dish_id(), dish.getName(), dish.getPrice()));
    }

    // close manually
    public void manuallyClose() {
        this.manuallyClosed = true;
        this.manuallyOpen = false;
    }

    // open manually
    public void manuallyOpen() {
       this.manuallyOpen = true;
       this.manuallyClosed = false;
    }

    public void resetManualStatus() {
        this.manuallyOpen = false;
        this.manuallyClosed = false;
    }

    public boolean isOpenNow() {
        // Manual overrides take precedence
        if (manuallyOpen) return true;      // manually opened
        if (manuallyClosed) return false;   // manually closed

        // Otherwise, check the schedule
        LocalTime now = LocalTime.now();
        DayOfWeek today = LocalDate.now().getDayOfWeek();
        return openingHours.isRestaurantOpen(today, now);
    }

    public boolean isManuallyClosed() {
        return manuallyClosed;
    }
    public boolean isManuallyOpen() {
        return manuallyOpen;
    }

}




