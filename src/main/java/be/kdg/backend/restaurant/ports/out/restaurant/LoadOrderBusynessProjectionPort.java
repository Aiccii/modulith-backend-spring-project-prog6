package be.kdg.backend.restaurant.ports.out.restaurant;

import be.kdg.backend.restaurant.domain.projection.OrderBusynessProjection;

import java.util.Optional;
import java.util.UUID;

public interface LoadOrderBusynessProjectionPort {
    Optional<OrderBusynessProjection> loadByRestaurantId(UUID restaurantId);
}
