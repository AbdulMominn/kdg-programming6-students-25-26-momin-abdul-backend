package be.kdg.prog6.project.adapters.out.persistence;

import be.kdg.prog6.project.domain.entities.Ids.OwnerId;
import be.kdg.prog6.project.domain.entities.Ids.RestaurantId;
import be.kdg.prog6.project.domain.entities.restaurant.Restaurant;
import be.kdg.prog6.project.domain.valueobjects.Address;
import be.kdg.prog6.project.domain.valueobjects.OpeningHours;
import be.kdg.prog6.project.ports.in.usecase.CreateRestaurantUseCase;
import be.kdg.prog6.project.ports.out.loading.LoadRestaurantPort;
import be.kdg.prog6.project.ports.out.updating.SaveRestaurantPort;
import org.springframework.stereotype.Repository;

import java.time.DayOfWeek;
import java.time.LocalTime;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

@Repository
public class RestaurantJpaAdapter implements SaveRestaurantPort, LoadRestaurantPort {

    private final RestaurantJpaRepository restaurantRepo;

    public RestaurantJpaAdapter(RestaurantJpaRepository restaurantRepo) {
        this.restaurantRepo = restaurantRepo;
    }

    public Optional<Restaurant> loadBy(OwnerId owner) {
        return restaurantRepo.findByOwnerId(owner.owner_id())
                .map(this::toDomainRestaurant);
    }


    private Restaurant toDomainRestaurant(RestaurantJpaEntity entity) {
        // Convert JPA Address -> domain Address
        Address address = new Address(
                entity.getAddress().getStreet(),
                entity.getAddress().getPostalCode(),
                entity.getAddress().getCity(),
                entity.getAddress().getCountry()
        );

        return new Restaurant(
                new RestaurantId(entity.getRestaurant_Id()),
                new OwnerId(entity.getOwnerId()),
                entity.getName(),
                address,
                entity.getEmail(),
                entity.getPictureUrls().stream().toList(),
                entity.getCuisineType(),
                entity.getPreparationTime()
        );
    }




    private LocalTime[] parse(String s) {
        if ("Closed".equalsIgnoreCase(s)) return null;
        String[] parts = s.split("-");
        return new LocalTime[]{LocalTime.parse(parts[0]), LocalTime.parse(parts[1])};
    }



    @Override
    public Restaurant save(Restaurant restaurant) {

        JpaAddress jpaAddress = new JpaAddress(
                restaurant.getAddress().getStreet(),
                restaurant.getAddress().getPostalCode(),
                restaurant.getAddress().getCity(),
                restaurant.getAddress().getCountry()
        );
        JpaOpeningHours jpaOpeningHours = JpaOpeningHours.fromDomain(restaurant.getOpeningHours());

        RestaurantJpaEntity entity = new RestaurantJpaEntity(
                restaurant.getOwnerId().owner_id(), // UUID
                restaurant.getName(),
                jpaAddress,
                restaurant.getEmail(),
                restaurant.getPicturesUrl(),
                restaurant.getCuisineType(),
                restaurant.getPreparation_time(),
                jpaOpeningHours
        );

        RestaurantJpaEntity saved = restaurantRepo.save(entity);

        return toDomainRestaurant(saved);
    }




}
