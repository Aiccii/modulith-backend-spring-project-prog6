package be.kdg.backend.restaurant.domain.restaurant;

import java.util.UUID;

public record RestaurantId(UUID uuid) {

    public static RestaurantId of(UUID uuid) {
        return new RestaurantId(uuid);
    }

    public static RestaurantId create() {
        return new RestaurantId(UUID.randomUUID());
    }


    //    public static PiggyBankNotFoundException notFoundForOwner(FamilyId owner) {
//        return new PiggyBankNotFoundException(String.format("Piggybank not found for owner %s", owner.uuid().toString()));
//    }




}

