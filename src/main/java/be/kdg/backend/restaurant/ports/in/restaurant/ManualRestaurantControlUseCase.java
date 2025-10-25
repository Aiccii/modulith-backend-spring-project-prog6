package be.kdg.backend.restaurant.ports.in.restaurant;

import be.kdg.backend.restaurant.domain.restaurant.Restaurant;

public interface ManualRestaurantControlUseCase {

    /**
     * Manually open the restaurant, overriding scheduled hours
     */
    Restaurant manuallyOpen(ManuallyOpenRestaurantCommand command);

    /**
     * Manually close the restaurant, overriding scheduled hours
     */
    Restaurant manuallyClose(ManuallyCloseRestaurantCommand command);

    /**
     * Clear manual override, returning to scheduled hours
     */
    Restaurant clearManualOverride(ClearManualOverrideCommand command);
}
