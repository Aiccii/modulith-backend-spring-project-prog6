package be.kdg.backend.orders.ports.in;

import be.kdg.backend.orders.domain.OrderId;

public record DeleteOrderCommand(OrderId orderId) {
}
