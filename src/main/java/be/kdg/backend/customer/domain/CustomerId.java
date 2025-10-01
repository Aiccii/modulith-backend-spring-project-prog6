package be.kdg.backend.customer.domain;

import java.util.UUID;

public record CustomerId(UUID uuid) {

    public static CustomerId from(UUID uuid) {
        return new CustomerId(uuid);
    }

    public static CustomerId create() {
        return new CustomerId(UUID.randomUUID());
    }



}
