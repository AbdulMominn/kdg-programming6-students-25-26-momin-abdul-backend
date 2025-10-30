package be.kdg.prog6.project.restaurantmanagement.adapter.out;

import be.kdg.prog6.project.restaurantmanagement.domain.valueobjects.CuisineType;
import jakarta.persistence.*;
import org.hibernate.sql.results.graph.Fetch;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table
public class RestaurantJpaEntity {

    @Id
    private UUID restaurantId;

    @Column(nullable = false)
    private UUID ownerId;
    @Column(nullable = false)
    private String name;
    @Embedded
    private JpaAddress address;
    @Column(nullable = false)
    private String email;
    @ElementCollection
    @Column(name="picture_url" ,length=2048)
    private List<String> pictureUrls;
    @Enumerated(EnumType.STRING)
    private CuisineType cuisineType;
    @Embedded
    private JpaOpeningHours openingHours;

    private boolean manuallyClosed;

    @Column(nullable = false)
    private int preparationTime;

    @OneToMany(mappedBy="restaurant", cascade=CascadeType.ALL, orphanRemoval=true)
    private List<DishJpaEntity> dishes = new ArrayList<>();


    public RestaurantJpaEntity() {
        this.restaurantId = UUID.randomUUID();
    }

    public RestaurantJpaEntity(UUID ownerId, String name, JpaAddress address, String email, List<String> pictureUrls, CuisineType cuisineType, int preparationTime, JpaOpeningHours openingHours) {
        this();
        this.ownerId = ownerId;
        this.name = name;
        this.address = address;
        this.email = email;
        this.pictureUrls = pictureUrls;
        this.cuisineType = cuisineType;
        this.preparationTime = preparationTime;
        this.openingHours = openingHours;
    }

    public RestaurantJpaEntity(UUID restaurantId, UUID ownerId, String name, JpaAddress address, String email, List<String> pictureUrls, CuisineType cuisineType, JpaOpeningHours openingHours, int preparationTime) {
        this.restaurantId = restaurantId;
        this.ownerId = ownerId;
        this.name = name;
        this.address = address;
        this.email = email;
        this.pictureUrls = pictureUrls;
        this.cuisineType = cuisineType;
        this.openingHours = openingHours;
        this.preparationTime = preparationTime;
    }

    public List<DishJpaEntity> getDishes() {
        return dishes;
    }

    public void setDishes(List<DishJpaEntity> dishes) {
        this.dishes = dishes;
    }

    public UUID getRestaurantId() {
        return restaurantId;
    }

    public void setRestaurantId(UUID restaurant_Id) {
        this.restaurantId = restaurant_Id;
    }

    public UUID getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(UUID ownerId) {
        this.ownerId = ownerId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public JpaAddress getAddress() {
        return address;
    }

    public void setAddress(JpaAddress address) {
        this.address = address;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public List<String> getPictureUrls() {
        return pictureUrls;
    }

    public void setPictureUrls(List<String> pictureUrls) {
        this.pictureUrls = pictureUrls;
    }

    public CuisineType getCuisineType() {
        return cuisineType;
    }

    public void setCuisineType(CuisineType cuisineType) {
        this.cuisineType = cuisineType;
    }

    public int getPreparationTime() {
        return preparationTime;
    }

    public void setPreparationTime(int preparationTime) {
        this.preparationTime = preparationTime;
    }

    public JpaOpeningHours getOpeningHours() {
        return openingHours;
    }

    public void setOpeningHours(JpaOpeningHours openingHours) {
        this.openingHours = openingHours;
    }

    public boolean isManuallyClosed() {
        return manuallyClosed;
    }

    public void setManuallyClosed(boolean restaurantClosed) {
        this.manuallyClosed = restaurantClosed;
    }
}
