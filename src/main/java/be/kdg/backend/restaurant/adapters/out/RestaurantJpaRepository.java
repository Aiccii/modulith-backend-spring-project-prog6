package be.kdg.backend.restaurant.adapters.out;

import be.kdg.backend.restaurant.domain.restaurant.Restaurant;
import be.kdg.backend.restaurant.domain.restaurant.RestaurantId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public interface RestaurantJpaRepository extends JpaRepository<RestaurantJpaEntity, UUID> {

    @Query("SELECT e FROM RestaurantEventJpaEntity e WHERE e.restaurant.id = :restaurantId AND e.date >= :fromDate ORDER BY e.date ASC")
    List<RestaurantEventJpaEntity> findEventsByRestaurantAndFromDate(@Param("restaurantId") UUID restaurantId, @Param("fromDate") LocalDateTime fromDate);



}
