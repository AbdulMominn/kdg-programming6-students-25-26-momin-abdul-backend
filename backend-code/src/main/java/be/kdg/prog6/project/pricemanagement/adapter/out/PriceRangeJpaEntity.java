package be.kdg.prog6.project.pricemanagement.adapter.out;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "price_range")
public class PriceRangeJpaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "effective_from", nullable = false)
    private LocalDateTime effectiveFrom;

    @Column(name = "cheap_max", nullable = false)
    private BigDecimal cheapMax;

    @Column(name = "regular_max", nullable = false)
    private BigDecimal regularMax;

    @Column(name = "expensive_max", nullable = false)
    private BigDecimal expensiveMax;

    @Column(name = "premium_min", nullable = false)
    private BigDecimal premiumMin;

    // Getters and setters
    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }
    public LocalDateTime getEffectiveFrom() { return effectiveFrom; }
    public void setEffectiveFrom(LocalDateTime effectiveFrom) { this.effectiveFrom = effectiveFrom; }
    public BigDecimal getCheapMax() { return cheapMax; }
    public void setCheapMax(BigDecimal cheapMax) { this.cheapMax = cheapMax; }
    public BigDecimal getRegularMax() { return regularMax; }
    public void setRegularMax(BigDecimal regularMax) { this.regularMax = regularMax; }
    public BigDecimal getExpensiveMax() { return expensiveMax; }
    public void setExpensiveMax(BigDecimal expensiveMax) { this.expensiveMax = expensiveMax; }
    public BigDecimal getPremiumMin() { return premiumMin; }
    public void setPremiumMin(BigDecimal premiumMin) { this.premiumMin = premiumMin; }
}