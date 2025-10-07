package be.kdg.prog6.project.adapters.out.persistence;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.util.UUID;

@Entity
@Table
public class RestaurantJpaEntity {

    @Id
    private UUID restaurant_Id;


    //add more attributes later
}
