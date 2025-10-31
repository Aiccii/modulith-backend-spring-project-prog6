package be.kdg.backend.restaurant.ports.in.projection;

import be.kdg.backend.restaurant.domain.restaurant.RestaurantId;

public record DishMarkedOutOfStockProjectionCommand(RestaurantId restaurantId) {
}

