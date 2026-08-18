package be.kdg.prog6.project.pricemanagement.port.in.commands;


import java.math.BigDecimal;
import java.time.LocalDateTime;

public record ChangePriceRangeCommand(
        LocalDateTime effectiveFrom,
        BigDecimal cheapMax,
        BigDecimal regularMax,
        BigDecimal expensiveMax,
        BigDecimal premiumMin
) {}