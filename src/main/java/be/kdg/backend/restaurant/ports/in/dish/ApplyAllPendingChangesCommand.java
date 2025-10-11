package be.kdg.backend.restaurant.ports.in.dish;

import be.kdg.backend.restaurant.domain.restaurant.RestaurantId;

public record ApplyAllPendingChangesCommand(RestaurantId restaurantId) {


    // command should have something that limits menu size

}
