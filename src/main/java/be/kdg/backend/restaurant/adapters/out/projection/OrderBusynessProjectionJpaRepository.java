package be.kdg.backend.restaurant.adapters.out.projection;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface OrderBusynessProjectionJpaRepository extends JpaRepository<OrderBusynessProjectionJpaEntity, UUID> {
    Optional<OrderBusynessProjectionJpaEntity> findByRestaurantId(UUID restaurantId);
}
