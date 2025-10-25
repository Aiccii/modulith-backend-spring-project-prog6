package be.kdg.backend.orders.domain;

import java.util.UUID;

public record OrderId(UUID id) {
    public OrderId() {
        this(UUID.randomUUID());
    }
}
