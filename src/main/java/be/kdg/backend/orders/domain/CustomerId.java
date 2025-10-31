package be.kdg.backend.orders.domain;

import java.util.UUID;

public record CustomerId(UUID id) {
    public static CustomerId of(UUID id) {
        return new CustomerId(id);
    }

    public static CustomerId create() {
        return new CustomerId(UUID.randomUUID());
    }
}
