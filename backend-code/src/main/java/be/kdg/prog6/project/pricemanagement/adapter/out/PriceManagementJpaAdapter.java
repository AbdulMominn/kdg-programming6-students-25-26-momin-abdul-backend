package be.kdg.prog6.project.pricemanagement.adapter.out;

import be.kdg.prog6.project.pricemanagement.domain.PriceHistory;
import be.kdg.prog6.project.pricemanagement.domain.PriceRange;
import be.kdg.prog6.project.pricemanagement.port.out.LoadPriceHistoryPort;
import be.kdg.prog6.project.pricemanagement.port.out.LoadPriceRangePort;
import be.kdg.prog6.project.pricemanagement.port.out.SavePriceHistoryPort;
import be.kdg.prog6.project.pricemanagement.port.out.SavePriceRangePort;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Repository
public class PriceManagementJpaAdapter implements LoadPriceHistoryPort, SavePriceHistoryPort,
        LoadPriceRangePort, SavePriceRangePort {

    private final PriceHistoryJpaRepository historyRepo;
    private final PriceRangeJpaRepository rangeRepo;

    public PriceManagementJpaAdapter(PriceHistoryJpaRepository historyRepo,
                                     PriceRangeJpaRepository rangeRepo) {
        this.historyRepo = historyRepo;
        this.rangeRepo = rangeRepo;
    }

    @Override
    public List<PriceHistory> loadByRestaurant(UUID restaurantId) {
        return historyRepo.findByRestaurantIdOrderByRecordedAtAsc(restaurantId).stream()
                .map(this::toDomainHistory)
                .collect(Collectors.toList());
    }

    @Override
    public List<PriceHistory> loadAll() {
        return historyRepo.findAll().stream()
                .map(this::toDomainHistory)
                .collect(Collectors.toList());
    }

    @Override
    public PriceHistory save(PriceHistory history) {
        PriceHistoryJpaEntity entity = new PriceHistoryJpaEntity();
        entity.setRestaurantId(history.getRestaurantId());
        entity.setRecordedAt(history.getRecordedAt());
        entity.setAverageMenuPrice(history.getAverageMenuPrice());
        entity.setCategory(history.getCategory());
        PriceHistoryJpaEntity saved = historyRepo.save(entity);
        return toDomainHistory(saved);
    }

    @Override
    public List<PriceRange> loadAllOrderedByEffectiveDate() {
        return rangeRepo.findAllByOrderByEffectiveFromAsc().stream()
                .map(this::toDomainRange)
                .collect(Collectors.toList());
    }

    @Override
    public PriceRange loadRangeForDate(LocalDateTime date) {
        List<PriceRange> ranges = loadAllOrderedByEffectiveDate();
        PriceRange applicable = ranges.get(0);
        for (PriceRange range : ranges) {
            if (!range.getEffectiveFrom().isAfter(date)) {
                applicable = range;
            } else {
                break;
            }
        }
        return applicable;
    }

    @Override
    public PriceRange save(PriceRange range) {
        PriceRangeJpaEntity entity = new PriceRangeJpaEntity();
        entity.setEffectiveFrom(range.getEffectiveFrom());
        entity.setCheapMax(range.getCheapMax());
        entity.setRegularMax(range.getRegularMax());
        entity.setExpensiveMax(range.getExpensiveMax());
        entity.setPremiumMin(range.getPremiumMin());
        PriceRangeJpaEntity saved = rangeRepo.save(entity);
        return toDomainRange(saved);
    }

    private PriceHistory toDomainHistory(PriceHistoryJpaEntity entity) {
        return new PriceHistory(
                entity.getRestaurantId(),
                entity.getRecordedAt(),
                entity.getAverageMenuPrice(),
                entity.getCategory()
        );
    }

    private PriceRange toDomainRange(PriceRangeJpaEntity entity) {
        return new PriceRange(
                entity.getEffectiveFrom(),
                entity.getCheapMax(),
                entity.getRegularMax(),
                entity.getExpensiveMax(),
                entity.getPremiumMin()
        );
    }
}