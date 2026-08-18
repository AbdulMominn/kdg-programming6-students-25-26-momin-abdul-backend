package be.kdg.prog6.project.pricemanagement.core;

import be.kdg.prog6.project.pricemanagement.domain.PriceHistory;
import be.kdg.prog6.project.pricemanagement.domain.PriceRange;
import be.kdg.prog6.project.pricemanagement.port.in.PriceEvolutionProjector;
import be.kdg.prog6.project.pricemanagement.port.out.LoadPriceHistoryPort;
import be.kdg.prog6.project.pricemanagement.port.out.LoadPriceRangePort;
import be.kdg.prog6.project.pricemanagement.port.out.SavePriceHistoryPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class PriceEvolutionProjectorImpl implements PriceEvolutionProjector {

    private static final Logger logger = LoggerFactory.getLogger(PriceEvolutionProjectorImpl.class);

    private final LoadPriceRangePort loadPriceRangePort;
    private final LoadPriceHistoryPort loadPriceHistoryPort;
    private final SavePriceHistoryPort savePriceHistoryPort;

    public PriceEvolutionProjectorImpl(LoadPriceRangePort loadPriceRangePort,
                                       LoadPriceHistoryPort loadPriceHistoryPort,
                                       SavePriceHistoryPort savePriceHistoryPort) {
        this.loadPriceRangePort = loadPriceRangePort;
        this.loadPriceHistoryPort = loadPriceHistoryPort;
        this.savePriceHistoryPort = savePriceHistoryPort;
    }

    @Override
    @Transactional
    public void projectPriceSnapshot(java.util.UUID restaurantId, BigDecimal averageMenuPrice, LocalDateTime recordedAt) {
        PriceRange range = loadPriceRangePort.loadRangeForDate(recordedAt);
        PriceHistory history = new PriceHistory(restaurantId, recordedAt, averageMenuPrice,
                range.determineCategory(averageMenuPrice));
        savePriceHistoryPort.save(history);
        logger.info("Projected price snapshot for restaurant {}: {} -> {}",
                restaurantId, averageMenuPrice, history.getCategory());

    }

    @Override
    @Transactional
    public void recalculateAllHistoricalCategories() {
        List<PriceHistory> allHistory = loadPriceHistoryPort.loadAll();
        for (PriceHistory history : allHistory) {
            PriceRange rangeAtTime = loadPriceRangePort.loadRangeForDate(history.getRecordedAt());
            history.recalculateCategory(rangeAtTime);
            savePriceHistoryPort.save(history);
        }
        logger.info("Recalculated {} historical price entries", allHistory.size());
    }
}