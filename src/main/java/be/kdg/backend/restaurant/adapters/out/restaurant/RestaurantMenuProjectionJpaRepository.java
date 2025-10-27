package be.kdg.backend.restaurant.adapters.out.restaurant;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface RestaurantMenuProjectionJpaRepository extends JpaRepository<RestaurantMenuProjectionJpaEntity, UUID> {
    Optional<RestaurantMenuProjectionJpaEntity> findByRestaurantId(UUID restaurantId);
}
