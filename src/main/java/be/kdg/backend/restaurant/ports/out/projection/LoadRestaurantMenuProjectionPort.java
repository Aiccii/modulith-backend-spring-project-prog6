package be.kdg.backend.restaurant.ports.out.projection;

import be.kdg.backend.restaurant.domain.projection.RestaurantMenuProjection;
import be.kdg.backend.restaurant.domain.restaurant.RestaurantId;

import java.util.List;
import java.util.Optional;

public interface LoadRestaurantMenuProjectionPort {
    Optional<RestaurantMenuProjection> loadBy(RestaurantId restaurantId);
    List<RestaurantMenuProjection> loadAll();
}

