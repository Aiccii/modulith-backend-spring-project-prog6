package be.kdg.backend.orders.adapters.out.order;

import be.kdg.backend.orders.domain.OrderStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface OrderJpaRepository extends JpaRepository<OrderJpaEntity, UUID> {
    List<OrderJpaEntity> findByStatusAndCreatedAtBefore(OrderStatus status, LocalDateTime createdBefore);
    Optional<OrderJpaEntity> findByTrackingToken(String trackingToken);
    List<OrderJpaEntity> findByRestaurantId(UUID restaurantId);
}
