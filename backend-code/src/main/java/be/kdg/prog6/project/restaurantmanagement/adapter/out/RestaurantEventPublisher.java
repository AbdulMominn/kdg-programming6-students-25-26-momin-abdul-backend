package be.kdg.prog6.project.restaurantmanagement.adapter.out;

import be.kdg.prog6.project.common.events.DishEditedEvent;
import be.kdg.prog6.project.common.events.DishPublishedEvent;
import be.kdg.prog6.project.common.events.DishUnpublishedEvent;
import be.kdg.prog6.project.restaurantmanagement.domain.Restaurant;
import be.kdg.prog6.project.restaurantmanagement.port.out.SaveRestaurantPort;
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
