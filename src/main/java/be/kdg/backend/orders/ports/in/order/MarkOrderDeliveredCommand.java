package be.kdg.backend.orders.ports.in.order;

import be.kdg.backend.orders.domain.OrderId;

public record MarkOrderDeliveredCommand(OrderId orderId) {
}
