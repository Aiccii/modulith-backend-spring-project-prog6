package be.kdg.backend.restaurant.domain.dish;

import be.kdg.backend.restaurant.domain.owner.OwnerId;

import java.util.UUID;

public record DishId(UUID uuid) {


    public static DishId of(UUID uuid) {
        return new DishId(uuid);
    }

    // for testing
    public static DishId create() {
        return new DishId(UUID.fromString("67300a22-5622-4797-ad49-62584f7892ad"));
    }

//    public static DishId create() {
//        return new DishId(UUID.randomUUID());
//    }


}
