package be.kdg.prog6.project.pricemanagement.domain;

import be.kdg.prog6.project.pricemanagement.domain.valueobjects.PriceCategory;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public class PriceRange {
    private final LocalDateTime effectiveFrom;
    private final BigDecimal cheapMax;
    private final BigDecimal regularMax;
    private final BigDecimal expensiveMax;
    private final BigDecimal premiumMin;

    public PriceRange(LocalDateTime effectiveFrom, BigDecimal cheapMax,
                      BigDecimal regularMax, BigDecimal expensiveMax, BigDecimal premiumMin) {
        this.effectiveFrom = effectiveFrom;
        this.cheapMax = cheapMax;
        this.regularMax = regularMax;
        this.expensiveMax = expensiveMax;
        this.premiumMin = premiumMin;
    }

    public PriceCategory determineCategory(BigDecimal averagePrice) {
        if (averagePrice.compareTo(cheapMax) < 0) return PriceCategory.CHEAP;
        if (averagePrice.compareTo(regularMax) <= 0) return PriceCategory.REGULAR;
        if (averagePrice.compareTo(expensiveMax) <= 0) return PriceCategory.EXPENSIVE;
        return PriceCategory.PREMIUM;
    }

    // Getters
    public LocalDateTime getEffectiveFrom() { return effectiveFrom; }
    public BigDecimal getCheapMax() { return cheapMax; }
    public BigDecimal getRegularMax() { return regularMax; }
    public BigDecimal getExpensiveMax() { return expensiveMax; }
    public BigDecimal getPremiumMin() { return premiumMin; }
}