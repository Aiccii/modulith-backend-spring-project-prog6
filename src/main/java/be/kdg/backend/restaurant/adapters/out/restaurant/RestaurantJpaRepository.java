package be.kdg.backend.restaurant.adapters.out.restaurant;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface RestaurantJpaRepository extends JpaRepository<RestaurantJpaEntity, UUID> {

    @Query("SELECT e FROM RestaurantEventJpaEntity e WHERE e.restaurant.id = :restaurantId AND e.date >= :fromDate ORDER BY e.date ASC")
    List<RestaurantEventJpaEntity> findEventsByRestaurantAndFromDate(@Param("restaurantId") UUID restaurantId, @Param("fromDate") LocalDateTime fromDate);

    @Query("SELECT DISTINCT r FROM RestaurantJpaEntity r LEFT JOIN FETCH r.address LEFT JOIN FETCH r.openingHours")
    List<RestaurantJpaEntity> findAllWithAddress();

    @Query("SELECT r FROM RestaurantJpaEntity r LEFT JOIN FETCH r.address LEFT JOIN FETCH r.openingHours WHERE r.id = :id")
    Optional<RestaurantJpaEntity> findByIdWithAddress(@Param("id") UUID id);

}
