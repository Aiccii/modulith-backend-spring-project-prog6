package be.kdg.backend.restaurant.domain.owner;


import java.util.UUID;

public record OwnerId(UUID uuid) {

    public static OwnerId of(UUID uuid) {
        return new OwnerId(uuid);
    }

    public static OwnerId create() {
        return new OwnerId(UUID.fromString("86ce3984-dce3-435f-8318-73f74b086b2b"));
    }

//    //public static OwnerId create() {
//        return new OwnerId(UUID.randomUUID());
//    }



}