package be.kdg.backend.orders.domain;

public enum OrderStatus {
    PENDING,      // Order created, waiting for restaurant owner decision
    ACCEPTED,     // Owner accepted the order
    REJECTED,     // Owner rejected the order
    READY,        // Order is ready for pickup
    PICKED_UP,    // Courier picked up the order
    DELIVERED,    // Order delivered to customer
    CANCELLED     // Order cancelled
}
