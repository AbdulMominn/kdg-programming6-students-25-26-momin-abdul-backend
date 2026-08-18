package be.kdg.prog6.project.ordermanagement.adapter.out;

import be.kdg.prog6.project.ordermanagement.domain.valueobjects.OrderState;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;
import java.util.UUID;

@Repository
public interface OrderJpaRepository extends JpaRepository<OrderJpaEntity, UUID> {
    List<OrderJpaEntity> findOrderJpaEntitiesByRestaurantIdAndState(UUID restaurantId, OrderState state);

    List<OrderJpaEntity> findOrderJpaEntitiesByRestaurantIdAndStateIn(UUID restaurantId, List<OrderState> states);

    @Query("SELECT o FROM OrderJpaEntity o WHERE o.state = 'PENDING_DECISION' AND o.decisionDeadline < :now")
    List<OrderJpaEntity> findOverdueOrders(@Param("now") LocalDateTime now);
}