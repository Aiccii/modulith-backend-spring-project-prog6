package be.kdg.backend.restaurant.ports.in.restaurant;

import be.kdg.backend.restaurant.domain.restaurant.Restaurant;

public interface UpdateRestaurantPriceRangeUseCase {
    Restaurant updatePriceRange(UpdateRestaurantPriceRangeCommand command);
}
