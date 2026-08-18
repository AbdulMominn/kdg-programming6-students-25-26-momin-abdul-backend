package be.kdg.prog6.project.pricemanagement.adapter.in.messaging;

import be.kdg.prog6.project.common.events.DishPublishedEvent;
import be.kdg.prog6.project.pricemanagement.port.in.PriceEvolutionProjector;
import be.kdg.prog6.project.restaurantmanagement.domain.Dish;
import be.kdg.prog6.project.restaurantmanagement.domain.Restaurant;
import be.kdg.prog6.project.restaurantmanagement.domain.RestaurantId;
import be.kdg.prog6.project.restaurantmanagement.domain.valueobjects.DishStatus;
import be.kdg.prog6.project.restaurantmanagement.port.out.LoadRestaurantPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Component
public class DishPublishedEventListener {

    private static final Logger logger = LoggerFactory.getLogger(DishPublishedEventListener.class);

    private final PriceEvolutionProjector projector;
    private final LoadRestaurantPort loadRestaurantPort;

    public DishPublishedEventListener(PriceEvolutionProjector projector,
                                      LoadRestaurantPort loadRestaurantPort) {
        this.projector = projector;
        this.loadRestaurantPort = loadRestaurantPort;
    }

    @EventListener(DishPublishedEvent.class)
    public void onDishPublished(DishPublishedEvent event) {
        logger.info("Dish published event received: {}", event);

        UUID restaurantId = event.restaurantId();
        Restaurant restaurant = loadRestaurantPort.loadByRestaurantId(new RestaurantId(restaurantId))
                .orElseThrow(() -> new IllegalArgumentException("Restaurant not found"));

        BigDecimal averageMenuPrice = calculateAverageMenuPrice(restaurant);
        projector.projectPriceSnapshot(restaurantId, averageMenuPrice, LocalDateTime.now());
    }

    private BigDecimal calculateAverageMenuPrice(Restaurant restaurant) {
        List<Dish> publishedDishes = restaurant.getDishes().stream()
                .filter(d -> d.getState() == DishStatus.PUBLISHED || d.isOutOfStock())
                .toList();

        if (publishedDishes.isEmpty()) {
            return BigDecimal.ZERO;
        }

        BigDecimal total = publishedDishes.stream()
                .map(dish -> BigDecimal.valueOf(dish.getPrice()))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return total.divide(BigDecimal.valueOf(publishedDishes.size()), 2, RoundingMode.HALF_UP);
    }
}