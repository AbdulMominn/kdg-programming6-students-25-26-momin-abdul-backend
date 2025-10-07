package be.kdg.prog6.project.adapters.out.persistence;

import be.kdg.prog6.project.ports.in.usecase.CreateRestaurantUseCase;
import be.kdg.prog6.project.ports.out.loading.LoadRestaurantPort;
import be.kdg.prog6.project.ports.out.updating.SaveRestaurantPort;
import org.springframework.stereotype.Repository;

@Repository
public class RestaurantJpaAdapter implements SaveRestaurantPort, LoadRestaurantPort {

    private final RestaurantJpaRepository restaurantRepo;

    public RestaurantJpaAdapter(RestaurantJpaRepository restaurantRepo) {
        this.restaurantRepo = restaurantRepo;
    }


}
