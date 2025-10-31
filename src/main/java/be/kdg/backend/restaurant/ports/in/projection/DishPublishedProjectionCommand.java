package be.kdg.backend.restaurant.ports.in.projection;

import be.kdg.backend.restaurant.domain.restaurant.RestaurantId;

public record DishPublishedProjectionCommand(RestaurantId restaurantId) {
}

