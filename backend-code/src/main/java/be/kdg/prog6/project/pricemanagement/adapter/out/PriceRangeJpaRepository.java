package be.kdg.prog6.project.pricemanagement.adapter.out;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.UUID;

public interface PriceRangeJpaRepository extends JpaRepository<PriceRangeJpaEntity, UUID> {
    List<PriceRangeJpaEntity> findAllByOrderByEffectiveFromAsc();
}