package be.kdg.backend.orders.ports.in.order;

import java.util.UUID;

public record CreateOrderCommand(
        UUID restaurantId,
        UUID customerId
) {
}
