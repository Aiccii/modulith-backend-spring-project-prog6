package be.kdg.backend.restaurant.ports.out.projection;

import be.kdg.backend.restaurant.domain.projection.RestaurantMenuProjection;

public interface UpdateRestaurantMenuProjectionPort {
    RestaurantMenuProjection update(RestaurantMenuProjection projection);
}

