package be.kdg.prog6.project.adapters.in.controllers;

import be.kdg.prog6.project.adapters.in.request.CreateRestaurantRequest;
import be.kdg.prog6.project.domain.entities.restaurant.Restaurant;
import be.kdg.prog6.project.ports.in.usecase.CreateRestaurantUseCase;
import be.kdg.prog6.project.ports.out.loading.LoadRestaurantPort;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RestaurantController {


    private final CreateRestaurantUseCase createRestaurantUseCase;
    private final LoadRestaurantPort loadRestaurantPort;

    public RestaurantController(CreateRestaurantUseCase createRestaurantUseCase, LoadRestaurantPort loadRestaurantPort) {
        this.createRestaurantUseCase = createRestaurantUseCase;
        this.loadRestaurantPort = loadRestaurantPort;
    }

    @PostMapping("/create-restautrant")
    public String createRestaurant(@RequestBody CreateRestaurantRequest request) throws Exception {
       //add command
        //add usecase
        return "Hello";
    }





}
