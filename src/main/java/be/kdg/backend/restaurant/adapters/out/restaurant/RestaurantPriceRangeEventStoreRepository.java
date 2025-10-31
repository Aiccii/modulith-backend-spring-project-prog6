package be.kdg.backend.restaurant.adapters.out.restaurant;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface RestaurantPriceRangeEventStoreRepository extends JpaRepository<RestaurantPriceRangeEventStoreJpaEntity, UUID> {
    List<RestaurantPriceRangeEventStoreJpaEntity> findByRestaurantIdOrderByOccurredAtAsc(UUID restaurantId);
    List<RestaurantPriceRangeEventStoreJpaEntity> findAllByOrderByOccurredAtAsc();
}
