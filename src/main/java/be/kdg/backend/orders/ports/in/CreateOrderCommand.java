package be.kdg.backend.orders.ports.in;

import java.util.UUID;

public record CreateOrderCommand(
        UUID restaurantId,
        UUID customerId
) {
}
