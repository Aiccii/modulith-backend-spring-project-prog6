package be.kdg.backend.restaurant.domain.dish;

import java.util.UUID;

public record DraftDishId(UUID uuid) {

    public static DraftDishId of(UUID uuid) {
        return new DraftDishId(uuid);
    }

    public static DraftDishId create() {
        return new DraftDishId(UUID.randomUUID());
    }
}


