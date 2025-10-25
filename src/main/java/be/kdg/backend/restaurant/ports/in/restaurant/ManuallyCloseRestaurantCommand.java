package be.kdg.backend.restaurant.ports.in.restaurant;

import be.kdg.backend.restaurant.domain.restaurant.RestaurantId;

public record ManuallyCloseRestaurantCommand(RestaurantId restaurantId) {
}
