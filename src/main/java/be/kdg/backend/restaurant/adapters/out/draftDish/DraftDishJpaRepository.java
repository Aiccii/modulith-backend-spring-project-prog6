package be.kdg.backend.restaurant.adapters.out.draftDish;

import be.kdg.backend.restaurant.domain.dish.DraftDish;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface DraftDishJpaRepository extends JpaRepository<DraftDishJpaEntity, UUID> {
    List<DraftDishJpaEntity> findAllByRestaurantId(UUID restaurantId);
}
