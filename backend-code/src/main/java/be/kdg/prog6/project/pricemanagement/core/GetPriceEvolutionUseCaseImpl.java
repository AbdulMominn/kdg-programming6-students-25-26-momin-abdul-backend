package be.kdg.prog6.project.pricemanagement.core;

import be.kdg.prog6.project.pricemanagement.domain.PriceHistory;
import be.kdg.prog6.project.pricemanagement.domain.valueobjects.PriceCategory;
import be.kdg.prog6.project.pricemanagement.port.in.usecases.GetPriceEvolutionUseCase;
import be.kdg.prog6.project.pricemanagement.port.out.LoadPriceHistoryPort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class GetPriceEvolutionUseCaseImpl implements GetPriceEvolutionUseCase {

    private final LoadPriceHistoryPort loadPriceHistoryPort;

    public GetPriceEvolutionUseCaseImpl(LoadPriceHistoryPort loadPriceHistoryPort) {
        this.loadPriceHistoryPort = loadPriceHistoryPort;
    }

    @Override
    public List<PriceHistory> getEvolution(UUID restaurantId) {
        return loadPriceHistoryPort.loadByRestaurant(restaurantId);
    }

    @Override
    public PriceCategory getCurrentCategory(UUID restaurantId) {
        List<PriceHistory> history = loadPriceHistoryPort.loadByRestaurant(restaurantId);
        if (history.isEmpty()) return PriceCategory.REGULAR; // default
        return history.get(history.size() - 1).getCategory(); // last entry = current
    }
}