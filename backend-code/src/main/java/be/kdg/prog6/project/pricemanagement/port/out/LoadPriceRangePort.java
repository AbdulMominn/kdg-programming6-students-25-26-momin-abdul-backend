package be.kdg.prog6.project.pricemanagement.port.out;

import be.kdg.prog6.project.pricemanagement.domain.PriceRange;
import java.time.LocalDateTime;
import java.util.List;

public interface LoadPriceRangePort {
    List<PriceRange> loadAllOrderedByEffectiveDate();
    PriceRange loadRangeForDate(LocalDateTime date);
}
