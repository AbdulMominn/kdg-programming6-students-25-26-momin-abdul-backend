package be.kdg.prog6.project.pricemanagement.port.out;

import be.kdg.prog6.project.pricemanagement.domain.PriceHistory;
import java.util.List;
import java.util.UUID;

public interface LoadPriceHistoryPort {
    List<PriceHistory> loadByRestaurant(UUID restaurantId);
    List<PriceHistory> loadAll();
}