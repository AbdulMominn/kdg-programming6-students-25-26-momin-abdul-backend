package be.kdg.prog6.project.adapters.out.persistence;

import be.kdg.prog6.project.domain.entities.restaurant.Restaurant;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface RestaurantJpaRepository extends JpaRepository<Restaurant, UUID> {


}
