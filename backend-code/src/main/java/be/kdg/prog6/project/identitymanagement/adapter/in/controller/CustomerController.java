package be.kdg.prog6.project.identitymanagement.adapter.in.controller;

import be.kdg.prog6.project.ordermanagement.domain.Coordinates;
import be.kdg.prog6.project.pricemanagement.port.in.usecases.GetPriceEvolutionUseCase;
import be.kdg.prog6.project.restaurantmanagement.adapter.in.response.*;
import be.kdg.prog6.project.restaurantmanagement.domain.Dish;
import be.kdg.prog6.project.restaurantmanagement.domain.OwnerId;
import be.kdg.prog6.project.restaurantmanagement.domain.Restaurant;
import be.kdg.prog6.project.restaurantmanagement.domain.RestaurantId;
import be.kdg.prog6.project.restaurantmanagement.domain.valueobjects.DeliveryTimeEstimate;
import be.kdg.prog6.project.restaurantmanagement.port.in.command.ManuallyOpenCloseRestaurantCommand;
import be.kdg.prog6.project.restaurantmanagement.port.in.usecases.CalculateDeliveryTimeUseCase;
import be.kdg.prog6.project.restaurantmanagement.port.in.usecases.FindRestaurantsUseCase;
import be.kdg.prog6.project.restaurantmanagement.port.in.usecases.GetAllDishesUseCase;
import be.kdg.prog6.project.restaurantmanagement.port.in.usecases.ManuallyOpenCloseRestaurantUseCase;
import org.springframework.http.ResponseEntity;
import org.springframework.security.oauth2.core.oidc.StandardClaimNames;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/restaurants") // base path for customer/public endpoints
public class CustomerController {

    private final FindRestaurantsUseCase findRestaurantsUseCase;
    private final GetAllDishesUseCase getAllDishesUseCase;
    private final ManuallyOpenCloseRestaurantUseCase manuallyOpenCloseRestaurantUseCase;
    private final GetPriceEvolutionUseCase getPriceEvolutionUseCase;
    private final CalculateDeliveryTimeUseCase calculateDeliveryTimeUseCase;

    public CustomerController(FindRestaurantsUseCase findRestaurantsUseCase, GetAllDishesUseCase getAllDishesUseCase, ManuallyOpenCloseRestaurantUseCase manuallyOpenCloseRestaurantUseCase, GetPriceEvolutionUseCase getPriceEvolutionUseCase, CalculateDeliveryTimeUseCase calculateDeliveryTimeUseCase) {
        this.findRestaurantsUseCase = findRestaurantsUseCase;
        this.getAllDishesUseCase = getAllDishesUseCase;
        this.manuallyOpenCloseRestaurantUseCase = manuallyOpenCloseRestaurantUseCase;
        this.getPriceEvolutionUseCase = getPriceEvolutionUseCase;
        this.calculateDeliveryTimeUseCase = calculateDeliveryTimeUseCase;
    }

    @GetMapping
    public ResponseEntity<List<RestaurantDTO>> findAll() {

        List<RestaurantDTO> restaurantsDtos = this.findRestaurantsUseCase.findAllRestaurants().stream()
                .map(restaurant ->{
                    String priceRange = getPriceEvolutionUseCase.getCurrentCategory(restaurant.getId().restaurant_id()).name().toLowerCase();
                    return new RestaurantDTO(
                            restaurant.getId().toString(),
                            restaurant.getName(),
                            new AddressDTO(
                                    restaurant.getAddress().getStreet(),
                                    restaurant.getAddress().getCity(),
                                    restaurant.getAddress().getPostalCode(),
                                    restaurant.getAddress().getCountry(),
                                    restaurant.getAddress().getLatitude(),
                                    restaurant.getAddress().getLongitude()
                            ),
                            restaurant.getEmail(),
                            restaurant.getPicturesUrl(),
                            restaurant.getCuisineType(),
                            restaurant.getPreparation_time(),
                            restaurant.getOpeningHours().toMap(),
                            restaurant.getOwnerId().owner_id().toString(),
                            restaurant.isManuallyClosed(),
                            restaurant.isManuallyOpen(),
                            priceRange
                    );

                } )
                .collect(Collectors.toList());

        return ResponseEntity.ok(restaurantsDtos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<RestaurantDTO> findById(@PathVariable UUID id) {
        var restaurant = findRestaurantsUseCase.findRestaurantById(new RestaurantId(id));
        if (restaurant == null) return ResponseEntity.notFound().build();
        String priceRange =  getPriceEvolutionUseCase.getCurrentCategory(restaurant.getId().restaurant_id()).name().toLowerCase();

        var dto = new RestaurantDTO(
                restaurant.getId().toString(),
                restaurant.getName(),
                new AddressDTO(
                        restaurant.getAddress().getStreet(),
                        restaurant.getAddress().getCity(),
                        restaurant.getAddress().getPostalCode(),
                        restaurant.getAddress().getCountry(),
                        restaurant.getAddress().getLatitude(),
                        restaurant.getAddress().getLongitude()
                ),
                restaurant.getEmail(),
                restaurant.getPicturesUrl(),
                restaurant.getCuisineType(),
                restaurant.getPreparation_time(),
                restaurant.getOpeningHours().toMap(),
                restaurant.getOwnerId().owner_id().toString(),
                restaurant.isManuallyClosed(),
                restaurant.isManuallyOpen(),
                priceRange
        );

        return ResponseEntity.ok(dto);
    }

    @GetMapping("/{restaurantId}/dishes")
    public ResponseEntity<List<CustomerDishDTO>> getDishes(@PathVariable UUID restaurantId) {
        List<Dish> dishes = getAllDishesUseCase.getAllDishesByRestaurant(new RestaurantId(restaurantId));
        List<CustomerDishDTO> dto = dishes.stream()
                .map(dish -> new CustomerDishDTO(
                        dish.getDishId().toString(),
                        dish.getName(),
                        dish.getDishType(),
                        dish.getFoodTags(),
                        dish.getPrice(),
                        dish.getPictureUrl(),
                        dish.getState(),
                        dish.isOutOfStock()
                ))
                .collect(Collectors.toList());

        return ResponseEntity.ok(dto);
    }

    @GetMapping("/{restaurantId}/check-open")
    public ResponseEntity<Boolean> checkIsOpen(@PathVariable UUID restaurantId) {
        boolean isOpen = manuallyOpenCloseRestaurantUseCase.isRestaurantOpen(
                new ManuallyOpenCloseRestaurantCommand(restaurantId)
        );
        return ResponseEntity.ok(isOpen);
    }

    @GetMapping("/{restaurantId}/delivery-estimate")
    public ResponseEntity<DeliveryTimeEstimateDTO> getDeliveryEstimate(
            @PathVariable UUID restaurantId,
            @RequestParam Double latitude,
            @RequestParam Double longitude) {

        Coordinates customerLocation = new Coordinates(latitude, longitude);
        DeliveryTimeEstimate estimate = calculateDeliveryTimeUseCase.calculateForRestaurant(
                new RestaurantId(restaurantId),
                customerLocation
        );

        return ResponseEntity.ok(new DeliveryTimeEstimateDTO(
                estimate.deliveryTimeMinutes(),
                estimate.preparationTimeMinutes(),
                estimate.busynessFactor(),
                estimate.totalEstimatedMinutes()
        ));
    }


}
