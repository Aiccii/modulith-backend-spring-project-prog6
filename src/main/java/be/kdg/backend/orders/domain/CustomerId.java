package be.kdg.backend.orders.domain;

import java.util.UUID;

public record CustomerId(UUID id) {
    public CustomerId() {
        this(UUID.randomUUID());
    }
}
