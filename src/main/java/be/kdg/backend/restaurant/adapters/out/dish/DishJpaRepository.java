package be.kdg.backend.restaurant.adapters.out.dish;

import be.kdg.backend.restaurant.domain.dish.Dish;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface DishJpaRepository extends JpaRepository<DishJpaEntity, UUID> {
    List<Dish> findAllByRestaurantId(UUID restaurantId);
}
