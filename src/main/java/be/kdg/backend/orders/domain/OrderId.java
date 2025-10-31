package be.kdg.backend.orders.domain;

import java.util.UUID;

public record OrderId(UUID id) {
    public static OrderId of(UUID id) {
        return new OrderId(id);
    }

    public static OrderId create() {
        return new OrderId(UUID.randomUUID());
    }
}
