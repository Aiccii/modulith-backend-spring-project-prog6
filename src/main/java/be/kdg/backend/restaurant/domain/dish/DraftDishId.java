package be.kdg.backend.restaurant.domain.dish;

import java.util.UUID;

public record DraftDishId(UUID uuid) {

    public static DraftDishId of(UUID uuid) {
        return new DraftDishId(uuid);
    }

    // for testing
    public static DraftDishId create() {
        return new DraftDishId(UUID.fromString("67300a22-5622-4797-ad49-62584f7892ac"));
    }

//    public static DraftDishId create() {
//        return new DraftDishId(UUID.randomUUID());
//    }



}


