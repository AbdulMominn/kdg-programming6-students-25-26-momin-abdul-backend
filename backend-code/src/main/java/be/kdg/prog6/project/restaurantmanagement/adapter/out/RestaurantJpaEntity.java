package be.kdg.prog6.project.restaurantmanagement.adapter.out;

import be.kdg.prog6.project.restaurantmanagement.domain.valueobjects.CuisineType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table
@Getter
@Setter
public class RestaurantJpaEntity {

    @Id
    private UUID restaurantId;

    @Column(nullable = false)
    private UUID ownerId;
    @Column(nullable = false)
    private String name;
    @Setter
    @Embedded
    private JpaAddress address;
    @Getter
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

    @Column(nullable = true)
    private boolean manuallyOpen;

    @Column(nullable = false)
    private int preparationTime;

    @OneToMany(mappedBy="restaurant", cascade=CascadeType.ALL, orphanRemoval=true)
    private List<DishJpaEntity> dishes = new ArrayList<>();


    public RestaurantJpaEntity() {
        this.restaurantId = UUID.randomUUID();
    }

    public RestaurantJpaEntity(UUID ownerId, String name, JpaAddress address, String email,
                               List<String> pictureUrls, CuisineType cuisineType,
                               int preparationTime, JpaOpeningHours openingHours) {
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
}
