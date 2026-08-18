package be.kdg.prog6.project.pricemanagement.adapter.out;

import be.kdg.prog6.project.pricemanagement.domain.valueobjects.PriceCategory;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "price_history")
public class PriceHistoryJpaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "restaurant_id", nullable = false)
    private UUID restaurantId;

    @Column(name = "recorded_at", nullable = false)
    private LocalDateTime recordedAt;

    @Column(name = "average_menu_price", nullable = false)
    private BigDecimal averageMenuPrice;

    @Enumerated(EnumType.STRING)
    @Column(name = "category", nullable = false)
    private PriceCategory category;

    // Getters and setters
    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }
    public UUID getRestaurantId() { return restaurantId; }
    public void setRestaurantId(UUID restaurantId) { this.restaurantId = restaurantId; }
    public LocalDateTime getRecordedAt() { return recordedAt; }
    public void setRecordedAt(LocalDateTime recordedAt) { this.recordedAt = recordedAt; }
    public BigDecimal getAverageMenuPrice() { return averageMenuPrice; }
    public void setAverageMenuPrice(BigDecimal averageMenuPrice) { this.averageMenuPrice = averageMenuPrice; }
    public PriceCategory getCategory() { return category; }
    public void setCategory(PriceCategory category) { this.category = category; }
}