package be.kdg.prog6.project.adapters.in.controllers;

import be.kdg.prog6.project.adapters.in.request.CreateRestaurantRequest;
import be.kdg.prog6.project.adapters.in.response.AddressDTO;
import be.kdg.prog6.project.adapters.in.response.RestaurantDTO;
import be.kdg.prog6.project.domain.entities.restaurant.Restaurant;
import be.kdg.prog6.project.domain.valueobjects.Address;
import be.kdg.prog6.project.domain.valueobjects.OpeningHours;
import be.kdg.prog6.project.ports.in.command.CreateRestaurantCommand;
import be.kdg.prog6.project.ports.in.usecase.CreateRestaurantUseCase;
import be.kdg.prog6.project.ports.out.loading.LoadRestaurantPort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
//@RequestMapping("/api/restaurants")
public class RestaurantController {


    private final CreateRestaurantUseCase createRestaurantUseCase;

    public RestaurantController(CreateRestaurantUseCase createRestaurantUseCase, LoadRestaurantPort loadRestaurantPort) {
        this.createRestaurantUseCase = createRestaurantUseCase;
    }

    @PostMapping("/create-restaurant")
    public ResponseEntity<RestaurantDTO> createRestaurant(@RequestBody CreateRestaurantRequest request) throws Exception {
        CreateRestaurantCommand command = new CreateRestaurantCommand(
                request.name(),
                new Address(request.address().street(),
                        request.address().postalCode(),
                        request.address().city(),
                        request.address().country()),
                request.email(),
                request.pictureUrl(),
                request.cuisineType(),
                request.preparation_time(),
                OpeningHours.from(request.openingHours()),
                request.ownerId());

        Restaurant restaurant = this.createRestaurantUseCase.createRestaurant(command);
        return ResponseEntity.ok(new RestaurantDTO(restaurant.getName(),
                new AddressDTO(
                        restaurant.getAddress().getStreet(),
                        restaurant.getAddress().getCity(),
                        restaurant.getAddress().getPostalCode(),
                        restaurant.getAddress().getCountry()
                ),
                restaurant.getEmail(),
                restaurant.getPicturesUrl(),
                restaurant.getCuisineType(),
                restaurant.getPreparation_time(),
                restaurant.getOpeningHours().toMap(),
                restaurant.getOwnerId().owner_id().toString()));
    }





}
