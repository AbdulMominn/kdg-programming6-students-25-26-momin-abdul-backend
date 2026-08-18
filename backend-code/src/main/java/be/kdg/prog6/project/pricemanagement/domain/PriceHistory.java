package be.kdg.prog6.project.pricemanagement.domain;

import be.kdg.prog6.project.pricemanagement.domain.valueobjects.PriceCategory;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public class PriceHistory {
    private final UUID restaurantId;
    private final LocalDateTime recordedAt;
    private final BigDecimal averageMenuPrice;
    private PriceCategory category;

    public PriceHistory(UUID restaurantId, LocalDateTime recordedAt,
                        BigDecimal averageMenuPrice, PriceCategory category) {
        this.restaurantId = restaurantId;
        this.recordedAt = recordedAt;
        this.averageMenuPrice = averageMenuPrice;
        this.category = category;
    }

    public void recalculateCategory(PriceRange range) {
        this.category = range.determineCategory(averageMenuPrice);
    }

    // Getters
    public UUID getRestaurantId() { return restaurantId; }
    public LocalDateTime getRecordedAt() { return recordedAt; }
    public BigDecimal getAverageMenuPrice() { return averageMenuPrice; }
    public PriceCategory getCategory() { return category; }
}
