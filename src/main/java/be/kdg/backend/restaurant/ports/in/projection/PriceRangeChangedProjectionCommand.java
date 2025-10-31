package be.kdg.backend.restaurant.ports.in.projection;

import be.kdg.backend.restaurant.domain.restaurant.PriceRange;
import be.kdg.backend.restaurant.domain.restaurant.RestaurantId;

public record PriceRangeChangedProjectionCommand(RestaurantId restaurantId, PriceRange newPriceRange) {
}

