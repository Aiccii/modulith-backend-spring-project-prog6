package be.kdg.backend.restaurant.adapters.out.dish;

import be.kdg.backend.restaurant.domain.dish.DishVisibility;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface DishJpaRepository extends JpaRepository<DishJpaEntity, UUID> {
    List<DishJpaEntity> findAllByRestaurantId(UUID restaurantId);
    long countByRestaurantIdAndDishVisibility(UUID restaurantId, DishVisibility dishVisibility);
}
