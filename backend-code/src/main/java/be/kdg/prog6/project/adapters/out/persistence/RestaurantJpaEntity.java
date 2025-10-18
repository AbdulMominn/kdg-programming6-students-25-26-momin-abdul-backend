package be.kdg.prog6.project.adapters.out.persistence;

import be.kdg.prog6.project.domain.valueobjects.CuisineType;
import be.kdg.prog6.project.domain.valueobjects.OpeningHours;
import jakarta.persistence.*;

import java.util.List;
import java.util.UUID;

@Entity
@Table
public class RestaurantJpaEntity {

    @Id
    private UUID restaurant_Id;

    @Column(nullable = false)
    private UUID ownerId;
    @Column(nullable = false)
    private String name;
    @Embedded
    private JpaAddress address;
    @Column(nullable = false)
    private String email;
    @ElementCollection
    @Column(name="picture_url")
    private List<String> pictureUrls;
    @Enumerated(EnumType.STRING)
    private CuisineType cuisineType;
    @Embedded
    private  JpaOpeningHours openingHours;
    @Column(nullable = false)
    private int preparationTime;



    public RestaurantJpaEntity() {
        this.restaurant_Id = UUID.randomUUID();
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


    public UUID getRestaurant_Id() {
        return restaurant_Id;
    }

    public void setRestaurant_Id(UUID restaurant_Id) {
        this.restaurant_Id = restaurant_Id;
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
}
