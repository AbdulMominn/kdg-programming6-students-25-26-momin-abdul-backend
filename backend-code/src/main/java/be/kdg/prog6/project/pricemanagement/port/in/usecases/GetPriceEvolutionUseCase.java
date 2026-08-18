package be.kdg.prog6.project.pricemanagement.port.in.usecases;

import be.kdg.prog6.project.pricemanagement.domain.PriceHistory;
import be.kdg.prog6.project.pricemanagement.domain.valueobjects.PriceCategory;

import java.util.List;
import java.util.UUID;

public interface GetPriceEvolutionUseCase {
    List<PriceHistory> getEvolution(UUID restaurantId);
    PriceCategory getCurrentCategory(UUID restaurantId);
}