package be.kdg.prog6.project.domain.entities.restaurant;

import be.kdg.prog6.project.common.events.DomainEvent;
import be.kdg.prog6.project.common.events.RestaurantCreatedEvent;
import be.kdg.prog6.project.domain.entities.Ids.OwnerId;
import be.kdg.prog6.project.domain.entities.Ids.RestaurantId;
import be.kdg.prog6.project.domain.valueobjects.*;
import be.kdg.prog6.project.ports.in.command.CreateRestaurantCommand;

import java.util.ArrayList;
import java.util.List;

public class Restaurant {

    private RestaurantId id;
    private String name;
    private OwnerId ownerId;
    private Address address;
    private Dish dish;
    private DishStatus dishStatus;
    private Menu menu;
    private  String email;
    private List<String> picturesUrl;
    private CuisineType cuisineType;
    private int preparation_time;
    private OpeningHours  openingHours;
    private final List<DomainEvent> domainEvents = new ArrayList<>();


    public Restaurant(String name, OwnerId ownerId, Address address, String email, List<String> picturesUrl, CuisineType cuisineType, int preparation_time, OpeningHours openingHours) {
        this.id = RestaurantId.create();
        this.name = name;
        this.ownerId = ownerId;
        this.address = address;
        this.email = email;
        this.picturesUrl = picturesUrl;
        this.cuisineType = cuisineType;
        this.preparation_time = preparation_time;
        this.openingHours = openingHours;

        domainEvents.add(new RestaurantCreatedEvent(ownerId.owner_id(), id.restaurant_id() , name, address, email, picturesUrl, cuisineType, preparation_time,openingHours));
    }

    public Restaurant(RestaurantId restaurantId, OwnerId ownerId, String name, Address address, String email, List<String> list, CuisineType cuisineType, int preparationTime) {
    this.id = restaurantId;
    this.name = name;
    this.ownerId = ownerId;
    this.address = address;
    this.email = email;
    this.picturesUrl = list;
    this.cuisineType = cuisineType;
    this.preparation_time = preparationTime;
    this.openingHours = new OpeningHours();
    }

    public static Restaurant createRestaurantForOwner(OwnerId ownerId, String name, Address address, String email, List<String> picturesUrl, CuisineType cuisineType,  int preparationTime, OpeningHours openingHours) {
        return new Restaurant(name,ownerId,address,email,picturesUrl, cuisineType, preparationTime, openingHours);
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

    public Dish getDish() {
        return dish;
    }

    public DishStatus getDishStatus() {
        return dishStatus;
    }

    public Menu getMenu() {
        return menu;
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
}




