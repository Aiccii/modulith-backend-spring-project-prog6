package be.kdg.backend.restaurant.ports.out.projection;

import be.kdg.backend.restaurant.domain.projection.OrderBusynessProjection;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface LoadOrderBusynessProjectionPort {
    Optional<OrderBusynessProjection> loadBy(UUID restaurantId);
    List<OrderBusynessProjection> loadAll();
}
