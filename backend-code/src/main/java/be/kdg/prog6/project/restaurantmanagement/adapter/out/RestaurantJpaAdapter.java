package be.kdg.prog6.project.restaurantmanagement.adapter.out;

import be.kdg.prog6.project.restaurantmanagement.domain.*;
import be.kdg.prog6.project.restaurantmanagement.domain.valueobjects.Address;
import be.kdg.prog6.project.restaurantmanagement.port.out.LoadRestaurantPort;
import be.kdg.prog6.project.restaurantmanagement.port.out.SaveRestaurantPort;
import org.springframework.stereotype.Repository;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class RestaurantJpaAdapter implements SaveRestaurantPort, LoadRestaurantPort {

    private final RestaurantJpaRepository restaurantRepo;

    public RestaurantJpaAdapter(RestaurantJpaRepository restaurantRepo) {
        this.restaurantRepo = restaurantRepo;
    }

    @Override
    public Optional<Restaurant> loadByOwnerId(OwnerId owner) {
        return restaurantRepo.findByOwnerId(owner.owner_id())
                .map(this::toDomainRestaurant);
    }

    @Override
    public Optional<Restaurant> loadByRestaurantId(RestaurantId restaurantId) {
        return restaurantRepo.findByRestaurantId(restaurantId.restaurant_id())
                .map(this::toDomainRestaurant);
    }

    @Override
    public List<Restaurant> findAll() {
        return restaurantRepo.findAll().stream()
                .map(this::toDomainRestaurant)
                .collect(Collectors.toList());
    }

//    @Override
//    public Restaurant save(Restaurant restaurant) {
//        RestaurantJpaEntity entity = toJpaEntity(restaurant);
//        RestaurantJpaEntity saved = restaurantRepo.save(entity);
//        return toDomainRestaurant(saved);
//    }  might delete later

    @Override
    public Restaurant save(Restaurant restaurant) {
        RestaurantJpaEntity entity = restaurantRepo
                .findById(restaurant.getId().restaurant_id())
                .orElseGet(RestaurantJpaEntity::new);

        updateJpaEntity(entity, restaurant);
        RestaurantJpaEntity saved = restaurantRepo.save(entity);
        return toDomainRestaurant(saved);
    }

//    private RestaurantJpaEntity toJpaEntity(Restaurant restaurant) {
//        RestaurantJpaEntity entity = new RestaurantJpaEntity();
//
//        if (restaurant.getId() != null) {
//            entity.setRestaurantId(restaurant.getId().restaurant_id());
//        }
//
//        entity.setOwnerId(restaurant.getOwnerId().owner_id());
//        entity.setName(restaurant.getName());
//        entity.setEmail(restaurant.getEmail());
//        entity.setCuisineType(restaurant.getCuisineType());
//        entity.setPreparationTime(restaurant.getPreparation_time());
//        entity.setPictureUrls(restaurant.getPicturesUrl());
//        entity.setManuallyClosed(restaurant.isManuallyClosed());
//        entity.setManuallyOpen(restaurant.isManuallyOpen());
//
//        entity.setAddress(new JpaAddress(
//                restaurant.getAddress().getStreet(),
//                restaurant.getAddress().getPostalCode(),
//                restaurant.getAddress().getCity(),
//                restaurant.getAddress().getCountry(),
//                restaurant.getAddress().getLatitude(),
//                restaurant.getAddress().getLongitude()
//        ));
//
//        entity.setOpeningHours(JpaOpeningHours.fromDomain(restaurant.getOpeningHours()));
//
//        entity.getDishes().clear();
//        restaurant.getDishes().forEach(dish -> {
//            DishJpaEntity jpaDish = new DishJpaEntity();
//            jpaDish.setDishId(dish.getDishId().dish_id());
//            jpaDish.setName(dish.getName());
//            jpaDish.setPrice(dish.getPrice());
//            jpaDish.setDishType(dish.getDishType());
//            jpaDish.setState(dish.getState());
//            jpaDish.setTags(dish.getFoodTags());                 // published tags
//            jpaDish.setPictureUrl(dish.getPictureUrl());
//            jpaDish.setOutOfStock(dish.isOutOfStock());
//
//            // Draft fields
//            jpaDish.setDraftName(dish.getDraftName());
//            jpaDish.setDraftPrice(dish.getDraftPrice());
//            jpaDish.setDraftType(dish.getDraftType());
//            jpaDish.setDraftTags(dish.getDraftFoodTags());       // draft tags
//            jpaDish.setDraftPictureUrl(dish.getDraftPictureUrl());
//            jpaDish.setHasPendingChanges(dish.isHasPendingChanges());
//
//            jpaDish.setRestaurant(entity);
//            entity.getDishes().add(jpaDish);
//        });
//
//        return entity;
//    }

    private void updateJpaEntity(RestaurantJpaEntity entity, Restaurant restaurant) {
        if (restaurant.getId() != null) {
            entity.setRestaurantId(restaurant.getId().restaurant_id());
        }

        entity.setOwnerId(restaurant.getOwnerId().owner_id());
        entity.setName(restaurant.getName());
        entity.setEmail(restaurant.getEmail());
        entity.setCuisineType(restaurant.getCuisineType());
        entity.setPreparationTime(restaurant.getPreparation_time());
        entity.setPictureUrls(restaurant.getPicturesUrl());
        entity.setManuallyClosed(restaurant.isManuallyClosed());
        entity.setManuallyOpen(restaurant.isManuallyOpen());

        // CRITICAL: Check if address exists
        if (restaurant.getAddress() != null) {
            entity.setAddress(new JpaAddress(
                    restaurant.getAddress().getStreet(),
                    restaurant.getAddress().getPostalCode(),
                    restaurant.getAddress().getCity(),
                    restaurant.getAddress().getCountry(),
                    restaurant.getAddress().getLatitude(),
                    restaurant.getAddress().getLongitude()
            ));
        } else {
            entity.setAddress(null); // or handle appropriately
        }

        if (restaurant.getOpeningHours() != null) {
            entity.setOpeningHours(JpaOpeningHours.fromDomain(restaurant.getOpeningHours()));
        }

        entity.getDishes().clear();
        if (restaurant.getDishes() != null) {
            restaurant.getDishes().forEach(dish -> {
                DishJpaEntity jpaDish = new DishJpaEntity();
                jpaDish.setDishId(dish.getDishId().dish_id());
                jpaDish.setName(dish.getName());
                jpaDish.setPrice(dish.getPrice());
                jpaDish.setDishType(dish.getDishType());
                jpaDish.setState(dish.getState());
                jpaDish.setTags(dish.getFoodTags());
                jpaDish.setPictureUrl(dish.getPictureUrl());
                jpaDish.setOutOfStock(dish.isOutOfStock());

                // Draft fields
                jpaDish.setDraftName(dish.getDraftName());
                jpaDish.setDraftPrice(dish.getDraftPrice());
                jpaDish.setDraftType(dish.getDraftType());
                jpaDish.setDraftTags(dish.getDraftFoodTags());
                jpaDish.setDraftPictureUrl(dish.getDraftPictureUrl());
                jpaDish.setHasPendingChanges(dish.isHasPendingChanges());

                jpaDish.setRestaurant(entity);
                entity.getDishes().add(jpaDish);
            });
        }
    }
    private Restaurant toDomainRestaurant(RestaurantJpaEntity entity) {
        Address address = new Address(
                entity.getAddress().getStreet(),
                entity.getAddress().getPostalCode(),
                entity.getAddress().getCity(),
                entity.getAddress().getCountry(),
                entity.getAddress().getLatitude(),
                entity.getAddress().getLongitude()
        );

        List<Dish> dishes = entity.getDishes().stream()
                .map(jpaDish -> {
                    Dish dish = new Dish(
                            new DishId(jpaDish.getDishId()),
                            jpaDish.getName(),
                            jpaDish.getDishType(),
                            jpaDish.getTags(),                  // published tags
                            jpaDish.getPrice(),
                            jpaDish.getPictureUrl(),
                            jpaDish.getState(),
                            jpaDish.isOutOfStock()
                    );

                    // Draft fields
                    dish.setDraftName(jpaDish.getDraftName());
                    dish.setDraftPrice(jpaDish.getDraftPrice());
                    dish.setDraftType(jpaDish.getDraftType());
                    dish.setDraftFoodTags(jpaDish.getDraftTags());      // draft tags
                    dish.setDraftPictureUrl(jpaDish.getDraftPictureUrl());
                    dish.setHasPendingChanges(jpaDish.isHasPendingChanges());

                    return dish;
                })
                .toList();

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

        restaurant.setOpeningHours(entity.getOpeningHours().toDomain());
        if (entity.isManuallyOpen()) {
            restaurant.manuallyOpen();
        } else if (entity.isManuallyClosed()) {
            restaurant.manuallyClose();
        }

        return restaurant;
    }
}
