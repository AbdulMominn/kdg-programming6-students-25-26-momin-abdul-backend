package be.kdg.prog6.project.pricemanagement.port.out;

import be.kdg.prog6.project.pricemanagement.domain.PriceHistory;

public interface SavePriceHistoryPort {
    PriceHistory save(PriceHistory history);
}