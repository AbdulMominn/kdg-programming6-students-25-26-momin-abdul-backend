package be.kdg.prog6.project.adapters.out.persistence;

import be.kdg.prog6.project.domain.entities.restaurant.Restaurant;
import be.kdg.prog6.project.ports.out.updating.SaveRestaurantPort;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;

@Component
public class RestaurantEventPublisher implements SaveRestaurantPort {

    private final ApplicationEventPublisher eventPublisher;

    public RestaurantEventPublisher(ApplicationEventPublisher eventPublisher) {
        this.eventPublisher = eventPublisher;
    }

    @Override
    public Restaurant save(Restaurant restaurant) {
        restaurant.getDomainEvents().forEach(eventPublisher::publishEvent);
        return restaurant;
    }

}
