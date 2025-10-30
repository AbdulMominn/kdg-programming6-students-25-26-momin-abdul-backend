package be.kdg.prog6.project.restaurantmanagement.adapter.out;

import be.kdg.prog6.project.restaurantmanagement.domain.*;
import be.kdg.prog6.project.restaurantmanagement.domain.valueobjects.Address;
import be.kdg.prog6.project.restaurantmanagement.domain.valueobjects.OpeningHours;
import be.kdg.prog6.project.restaurantmanagement.port.out.LoadRestaurantPort;
import be.kdg.prog6.project.restaurantmanagement.port.out.SaveRestaurantPort;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class RestaurantJpaAdapter implements SaveRestaurantPort, LoadRestaurantPort {

    private final RestaurantJpaRepository restaurantRepo;

    public RestaurantJpaAdapter(RestaurantJpaRepository restaurantRepo) {
        this.restaurantRepo = restaurantRepo;
    }

    public Optional<Restaurant> loadByOwnerId(OwnerId owner) {
        return restaurantRepo.findByOwnerId(owner.owner_id())
                .map(this::toDomainRestaurant);
    }
    public Optional<Restaurant> loadByRestaurantId(RestaurantId restaurantId) {
        return restaurantRepo.findByRestaurantId(restaurantId.restaurant_id()).map(this::toDomainRestaurant);
    }

    @Override
    public List<Restaurant> findAll() {
        return restaurantRepo.findAll().stream().map(this::toDomainRestaurant).collect(Collectors.toList());
    }


    @Override
    public Restaurant save(Restaurant restaurant) {
        RestaurantJpaEntity entity = toJpaEntity(restaurant);
        RestaurantJpaEntity saved = restaurantRepo.save(entity);
        return toDomainRestaurant(saved);
    }

    private RestaurantJpaEntity toJpaEntity(Restaurant restaurant) {
        RestaurantJpaEntity entity;
        JpaAddress jpaAddress = new JpaAddress(
                restaurant.getAddress().getStreet(),
                restaurant.getAddress().getPostalCode(),
                restaurant.getAddress().getCity(),
                restaurant.getAddress().getCountry()
        );
        JpaOpeningHours jpaOpeningHours = JpaOpeningHours.fromDomain(restaurant.getOpeningHours());

        if (restaurant.getId() != null) {
            entity = restaurantRepo.findByRestaurantId(restaurant.getId().restaurant_id())
                    .orElse(new RestaurantJpaEntity(
                            restaurant.getId().restaurant_id(),
                            restaurant.getOwnerId().owner_id(),
                            restaurant.getName(),
                            jpaAddress,
                            restaurant.getEmail(),
                            restaurant.getPicturesUrl(),
                            restaurant.getCuisineType(),
                            jpaOpeningHours,
                            restaurant.getPreparation_time()
                    ));
        } else {
            entity = new RestaurantJpaEntity(
                    restaurant.getOwnerId().owner_id(),
                    restaurant.getName(),
                    jpaAddress,
                    restaurant.getEmail(),
                    restaurant.getPicturesUrl(),
                    restaurant.getCuisineType(),
                    restaurant.getPreparation_time(),
                    jpaOpeningHours

            );
        }

        List<DishJpaEntity> jpaDishes = restaurant.getDishes().stream()
                .map(dish -> {
                    DishJpaEntity jpaDish = new DishJpaEntity();
                    jpaDish.setDishId(dish.getDishId().dish_id());
                    jpaDish.setName(dish.getName());
                    jpaDish.setPrice(dish.getPrice());
                    jpaDish.setDishType(dish.getDishType());
                    jpaDish.setState(dish.getState());
                    jpaDish.setTag(dish.getFoodTags());
                    jpaDish.setPictureUrl(dish.getPictureUrl());
                    jpaDish.setOutOfStock(dish.isOutOfStock());
                    jpaDish.setRestaurant(entity);
                    return jpaDish;
                })
                .collect(Collectors.toList());

        entity.getDishes().clear();
        entity.getDishes().addAll(jpaDishes);
        entity.setManuallyClosed(restaurant.getManuallyClosed());
        return entity;
    }

    private Restaurant toDomainRestaurant(RestaurantJpaEntity entity) {
        Address address = new Address(
                entity.getAddress().getStreet(),
                entity.getAddress().getPostalCode(),
                entity.getAddress().getCity(),
                entity.getAddress().getCountry()
        );

        List<Dish> dishes = null;
        if (entity.getDishes() != null) {
            dishes = entity.getDishes().stream()
                    .map(jpaDish -> new Dish(
                            new DishId(jpaDish.getDishId()),
                            jpaDish.getName(),
                            jpaDish.getDishType(),
                            jpaDish.getTag(),
                            jpaDish.getPrice(),
                            jpaDish.getPictureUrl(),
                            jpaDish.getState(),
                            jpaDish.isOutOfStock()
                    ))
                    .toList();
        }

        OpeningHours openingHours = entity.getOpeningHours().toDomain();

        Restaurant restaurant = new Restaurant(
                new RestaurantId(entity.getRestaurantId()),
                new OwnerId(entity.getOwnerId()),
                entity.getName(),
                address,
                entity.getEmail(),
                entity.getPictureUrls(),
                entity.getCuisineType(),
                entity.getPreparationTime(),
                dishes
        );
        restaurant.setOpeningHours(openingHours);
        restaurant.setManuallyClosed(entity.isManuallyClosed());

        return restaurant;
    }

}
