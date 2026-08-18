package be.kdg.prog6.project.pricemanagement.port.out;

import be.kdg.prog6.project.pricemanagement.domain.PriceRange;

public interface SavePriceRangePort {
    PriceRange save(PriceRange range);
}