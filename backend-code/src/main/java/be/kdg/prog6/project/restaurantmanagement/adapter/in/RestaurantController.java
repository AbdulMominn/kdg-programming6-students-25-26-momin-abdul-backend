package be.kdg.prog6.project.restaurantmanagement.adapter.in;


import be.kdg.prog6.project.restaurantmanagement.adapter.in.request.AddDishRequest;
import be.kdg.prog6.project.restaurantmanagement.adapter.in.request.CreateRestaurantRequest;
import be.kdg.prog6.project.restaurantmanagement.adapter.in.request.EditDishRequest;
import be.kdg.prog6.project.restaurantmanagement.adapter.in.response.AddressDTO;
import be.kdg.prog6.project.restaurantmanagement.adapter.in.response.DishDTO;
import be.kdg.prog6.project.restaurantmanagement.adapter.in.response.OwnerInfoSecured;
import be.kdg.prog6.project.restaurantmanagement.adapter.in.response.RestaurantDTO;
import be.kdg.prog6.project.restaurantmanagement.domain.*;
import be.kdg.prog6.project.restaurantmanagement.domain.valueobjects.Address;
import be.kdg.prog6.project.restaurantmanagement.domain.valueobjects.OpeningHours;
import be.kdg.prog6.project.restaurantmanagement.port.in.command.*;
import be.kdg.prog6.project.restaurantmanagement.port.in.usecases.*;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.oidc.StandardClaimNames;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;


import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/owner/restaurant")
@PreAuthorize("hasAuthority('owner')")
public class RestaurantController {


    private final CreateRestaurantUseCase createRestaurantUseCase;
    private final AddDishUseCase addDishUseCase;
    private final EditDishUseCase editDishUseCase;
    private final PublishDishUseCase publishDishUseCase;
    private final UnpublishDishUseCase unpublishDishUseCase;
    private final MarkDishBackInStockUseCase  markDishBackInStockUseCase;
    private final MarkDishOutOfStockUseCase  markDishOutOfStockUseCase;
    private final ManuallyOpenCloseRestaurantUseCase manuallyOpenCloseRestaurantUseCase;
    private final FindRestaurantsUseCase findRestaurantsUseCase;
    private final GetAllDishesUseCase getAllDishesUseCase;
    private final PublishAllPendingDishesUseCase publishAllPendingDishesUseCase;

    public RestaurantController(CreateRestaurantUseCase createRestaurantUseCase, AddDishUseCase addDishUseCase, EditDishUseCase editDishUseCase, PublishDishUseCase publishDishUseCase, UnpublishDishUseCase unpublishDishUseCase, MarkDishBackInStockUseCase markDishBackInStockUseCase, MarkDishOutOfStockUseCase markDishOutOfStockUseCase, ManuallyOpenCloseRestaurantUseCase manuallyOpenCloseRestaurantUseCase, FindRestaurantsUseCase findRestaurantsUseCase, GetAllDishesUseCase getAllDishesUseCase, PublishAllPendingDishesUseCase publishAllPendingDishesUseCase) {
        this.createRestaurantUseCase = createRestaurantUseCase;
        this.addDishUseCase = addDishUseCase;
        this.editDishUseCase = editDishUseCase;
        this.publishDishUseCase = publishDishUseCase;
        this.unpublishDishUseCase = unpublishDishUseCase;
        this.markDishBackInStockUseCase = markDishBackInStockUseCase;
        this.markDishOutOfStockUseCase = markDishOutOfStockUseCase;
        this.manuallyOpenCloseRestaurantUseCase = manuallyOpenCloseRestaurantUseCase;
        this.findRestaurantsUseCase = findRestaurantsUseCase;
        this.getAllDishesUseCase = getAllDishesUseCase;
        this.publishAllPendingDishesUseCase = publishAllPendingDishesUseCase;
    }

    @GetMapping
    public ResponseEntity<RestaurantDTO> getRestaurants(@AuthenticationPrincipal Jwt token){
        String subjectId = token.getClaimAsString(StandardClaimNames.SUB);
        Restaurant restaurant = findRestaurantsUseCase.findRestaurantByOwnerId(new OwnerId(UUID.fromString(subjectId)));
        if (restaurant == null) {
            return ResponseEntity.ok(null);
        }
        RestaurantDTO restaurantDTO = new RestaurantDTO(restaurant.getId().toString(),restaurant.getName(),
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
                ""
        );


        return ResponseEntity.ok(restaurantDTO);
    }

    @PostMapping("/create-restaurant")
    public ResponseEntity<RestaurantDTO> createRestaurant(@RequestBody CreateRestaurantRequest request ,@AuthenticationPrincipal Jwt token) throws Exception {
        String subjectId = token.getClaimAsString(StandardClaimNames.SUB);
        CreateRestaurantCommand command = new CreateRestaurantCommand(
                request.name(),
                new Address(request.address().street(),
                        request.address().postalCode(),
                        request.address().city(),
                        request.address().country(), request.address().latitude(), request.address().longitude()),
                request.email(),
                request.pictureUrl(),
                request.cuisineType(),
                request.preparation_time(),
                OpeningHours.from(request.openingHours()),
                UUID.fromString(subjectId)

        );

        Restaurant restaurant = this.createRestaurantUseCase.createRestaurant(command);
        return ResponseEntity.ok(new RestaurantDTO(restaurant.getId().toString(),restaurant.getName(),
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
                ""

        ));
    }

    @PostMapping("/{restaurantId}/dishes/create")
    public ResponseEntity<Void> createDish(
            @PathVariable UUID restaurantId,
            @RequestBody AddDishRequest request
    ) {
        AddDishCommand command = new AddDishCommand(restaurantId,
                request.name(),
                request.price(),
                request.type(),
                request.tags(),
                request.picture());
        addDishUseCase.handle(command);

        return ResponseEntity.ok().build();
    }
    @GetMapping("/{restaurantId}/dishes")
    public ResponseEntity<List<DishDTO>> getDishesByRestaurant (@PathVariable UUID restaurantId){
       List<Dish> dishes = getAllDishesUseCase.getAllDishesByRestaurant(new RestaurantId(restaurantId));
        List<DishDTO> dishesDTO = dishes.stream()
                .map(dish -> new DishDTO(
                        dish.getDishId().toString(),
                        dish.getName(),
                        dish.getDraftName(),
                        dish.getDishType(),
                        dish.getDraftType(),
                        dish.getFoodTags(),
                        dish.getPrice(),
                        dish.getDraftPrice(),
                        dish.getPictureUrl(),
                        dish.getDraftPictureUrl(),
                        dish.getDraftFoodTags(),
                        dish.getState(),
                        dish.isOutOfStock(),
                        dish.isHasPendingChanges()
                )).toList();
        return ResponseEntity.ok(dishesDTO);
    }


    @PutMapping("/{restaurantId}/dishes/{dishId}/edit")
    public ResponseEntity<Void> editDish(@PathVariable String restaurantId,
                                         @PathVariable String dishId,
                                         @RequestBody EditDishRequest request) {
       EditDishCommand command = new EditDishCommand(new RestaurantId(UUID.fromString(restaurantId)).restaurant_id(),
               new DishId(UUID.fromString(dishId)).dish_id(),
               request.draftName(),
               request.draftPrice(),
               request.draftFoodType(),
               request.draftFoodTags(),
               request.draftPictureUrl());

        System.out.println(
                request.draftFoodTags() + ", " +
                        request.draftName() + ", " +
                        request.draftPrice() + ", " +
                        request.draftFoodType()+ ", " +
                        request.draftName());

        editDishUseCase.editDish(command);

        return ResponseEntity.ok().build();
    }

    @PutMapping("/{restaurantId}/dishes/{dishId}/publish")
    public ResponseEntity<Void> publishDish(@PathVariable String restaurantId,
                                            @PathVariable String dishId) {
        publishDishUseCase.publishDish(new PublishDishCommand(
                new RestaurantId(UUID.fromString(restaurantId)).restaurant_id(),
                new DishId(UUID.fromString(dishId)).dish_id()
        ));
        return ResponseEntity.noContent().build(); // 204  means  success with no returns
    }

    @PutMapping("/{restaurantId}/dishes/{dishId}/unpublish")
    public ResponseEntity<Void> unpublishDish(@PathVariable String restaurantId,
                                              @PathVariable String dishId) {
        unpublishDishUseCase.unpublishDish(new UnpublishDishCommand(
                new RestaurantId(UUID.fromString(restaurantId)).restaurant_id(),
                new DishId(UUID.fromString(dishId)).dish_id()
        ));
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{restaurantId}/dishes/{dishId}/out-of-stock")
    public ResponseEntity<Void> markDishOutOfStock(@PathVariable UUID restaurantId,
                                                   @PathVariable UUID dishId) {
        markDishOutOfStockUseCase.markOutOfStock(new MarkDishOutOfStockCommand(restaurantId, dishId));
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{restaurantId}/dishes/{dishId}/back-in-stock")
    public ResponseEntity<Void> markDishBackInStock(@PathVariable UUID restaurantId,
                                                    @PathVariable UUID dishId) {
        markDishBackInStockUseCase.markBackInStock(new MarkDishBackInStockCommand(restaurantId, dishId));
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{restaurantId}/manual-close")
    public ResponseEntity<Void> manuallyClose(@PathVariable UUID restaurantId) {
        manuallyOpenCloseRestaurantUseCase.manuallyClose(new ManuallyOpenCloseRestaurantCommand(restaurantId));
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{restaurantId}/manual-open")
    public ResponseEntity<Void> manuallyOpen(@PathVariable UUID restaurantId) {
        manuallyOpenCloseRestaurantUseCase.manuallyOpen(new ManuallyOpenCloseRestaurantCommand(restaurantId));
        return ResponseEntity.ok().build();
    }
    @PutMapping("/{restaurantId}/reset-status")
    public ResponseEntity<Void> resetManualStatus(@PathVariable UUID restaurantId) {
        manuallyOpenCloseRestaurantUseCase.resetManualStatus(new ManuallyOpenCloseRestaurantCommand(restaurantId));
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{restaurantId}/check-open")
    public ResponseEntity<Boolean> checkIsOpen(@PathVariable UUID restaurantId) {
        boolean isOpen = manuallyOpenCloseRestaurantUseCase.isRestaurantOpen(
                new ManuallyOpenCloseRestaurantCommand(restaurantId)
        );
        return ResponseEntity.ok(isOpen);
    }

    @PostMapping("/{restaurantId}/dishes/publish-all-pending")
    public ResponseEntity<Integer> publishAllPending(@PathVariable UUID restaurantId) {
        int count = publishAllPendingDishesUseCase.publishAllPendingDishes(
                new PublishAllPendingDishesCommand(new RestaurantId(restaurantId)));
        return ResponseEntity.ok(count);
    }


    private static OwnerInfoSecured getInfoFromToken(Jwt token, String message){
        return OwnerInfoSecured.builder()
                .subjectid(token.getClaimAsString(StandardClaimNames.SUB))
                .firstName(token.getClaimAsString(StandardClaimNames.GIVEN_NAME))
                .lastName(token.getClaimAsString(StandardClaimNames.FAMILY_NAME))
                .email(token.getClaimAsString(StandardClaimNames.EMAIL))
                .message(message)
                .build();

    }
}
