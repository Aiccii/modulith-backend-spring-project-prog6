package be.kdg.backend.orders.ports.in.order;

import be.kdg.backend.orders.domain.OrderId;

public record RejectOrderCommand(OrderId orderId, String rejectionReason) {
}
