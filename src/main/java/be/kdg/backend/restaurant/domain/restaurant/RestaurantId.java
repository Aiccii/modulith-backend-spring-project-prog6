package be.kdg.backend.restaurant.domain.restaurant;

import java.util.UUID;

public record RestaurantId(UUID uuid) {

    public static RestaurantId of(UUID uuid) {
        return new RestaurantId(uuid);
    }

    // for testing
    public static RestaurantId create() {
        return new RestaurantId(UUID.fromString("6d87fb1e-9665-4bd2-9be3-2e9abcd9d2c6"));
    }

//    public static RestaurantId create() {
//        return new RestaurantId(UUID.randomUUID());
//    }





}

