package be.kdg.backend.restaurant.adapters.out.dish;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Repository
public interface VisibilityDateChangerJpaRepository extends JpaRepository<VisibilityDateChangerJpaEntity, UUID> {

    /**
     * Finds all scheduled changes that are due (scheduled date is before or equal to the given time)
     * and have not been applied yet
     */
    List<VisibilityDateChangerJpaEntity> findByScheduledDateBeforeAndAppliedFalse(LocalDateTime date);

    /**
     * Finds all pending scheduled changes for a specific dish
     */
    List<VisibilityDateChangerJpaEntity> findByDishIdAndAppliedFalse(UUID dishId);
}
