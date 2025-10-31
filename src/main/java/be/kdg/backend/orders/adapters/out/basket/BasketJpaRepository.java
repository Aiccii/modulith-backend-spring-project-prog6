package be.kdg.backend.orders.adapters.out.basket;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface BasketJpaRepository extends JpaRepository<BasketJpaEntity, UUID> {
    Optional<BasketJpaEntity> findBySessionId(String sessionId);
    Optional<BasketJpaEntity> findByCustomerId(UUID customerId);
    void deleteBySessionId(String sessionId);
}
