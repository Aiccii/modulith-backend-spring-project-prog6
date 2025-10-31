package be.kdg.backend.restaurant.ports.out.projection;

import be.kdg.backend.restaurant.domain.projection.OrderBusynessProjection;

public interface UpdateOrderBusynessProjectionPort {
    OrderBusynessProjection update(OrderBusynessProjection projection);
}
