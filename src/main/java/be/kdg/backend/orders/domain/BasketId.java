package be.kdg.backend.orders.domain;

import java.util.UUID;

public record BasketId(UUID uuid) {
    public static BasketId create() {
        return new BasketId(UUID.randomUUID());
    }

    public static BasketId of(UUID uuid) {
        return new BasketId(uuid);
    }
}
