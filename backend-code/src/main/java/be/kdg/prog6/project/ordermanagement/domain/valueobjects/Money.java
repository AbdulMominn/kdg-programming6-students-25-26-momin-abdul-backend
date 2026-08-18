package be.kdg.prog6.project.ordermanagement.domain.valueobjects;

import java.math.BigDecimal;
import java.math.RoundingMode;

public record Money(BigDecimal amount) {
    public Money {
        if (amount == null) throw new IllegalArgumentException("Amount cannot be null");
        if (amount.compareTo(BigDecimal.ZERO) < 0) throw new IllegalArgumentException("Amount cannot be negative");
        amount = amount.setScale(2, RoundingMode.HALF_UP); // always 2 decimals
    }

    public Money add(Money other) {
        return new Money(this.amount.add(other.amount));
    }

    public Money multiply(int quantity) {
        return new Money(this.amount.multiply(BigDecimal.valueOf(quantity)));
    }

    public static Money zero() {
        return new Money(BigDecimal.ZERO);
    }

    public static Money of(double value) {
        return new Money(BigDecimal.valueOf(value));
    }

    @Override
    public String toString() {
        return amount.setScale(2, RoundingMode.HALF_UP) + " €";
    }
}