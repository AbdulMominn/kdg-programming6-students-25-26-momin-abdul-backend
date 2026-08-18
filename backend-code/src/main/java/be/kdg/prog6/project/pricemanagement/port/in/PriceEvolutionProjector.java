package be.kdg.prog6.project.pricemanagement.port.in;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public interface PriceEvolutionProjector {
    void projectPriceSnapshot(UUID restaurantId, BigDecimal averageMenuPrice, LocalDateTime recordedAt);
    void recalculateAllHistoricalCategories();
}