package be.kdg.backend.orders.domain;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Order {
    private OrderId id;
    private UUID restaurantId;
    private CustomerId customerId;
    private OrderStatus status;
    private String rejectionReason;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private List<Object> uncommittedEvents = new ArrayList<>();

    // for new orders
    public Order(OrderId id, UUID restaurantId, CustomerId customerId) {
        this.id = id;
        this.restaurantId = restaurantId;
        this.customerId = customerId;
        this.status = OrderStatus.PENDING;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    // for restoring from persistence
    public Order(OrderId id, UUID restaurantId, CustomerId customerId, OrderStatus status,
                 String rejectionReason, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.restaurantId = restaurantId;
        this.customerId = customerId;
        this.status = status;
        this.rejectionReason = rejectionReason;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public void accept() {
        if (this.status != OrderStatus.PENDING) {
            throw new IllegalStateException("Only pending orders can be accepted");
        }
        this.status = OrderStatus.ACCEPTED;
        this.updatedAt = LocalDateTime.now();
    }

    public void reject(String reason) {
        if (this.status != OrderStatus.PENDING) {
            throw new IllegalStateException("Only pending orders can be rejected");
        }
        if (reason == null || reason.trim().isEmpty()) {
            throw new IllegalArgumentException("Rejection reason is required");
        }
        this.status = OrderStatus.REJECTED;
        this.rejectionReason = reason;
        this.updatedAt = LocalDateTime.now();
    }

    public void markReady() {
        if (this.status != OrderStatus.ACCEPTED) {
            throw new IllegalStateException("Only accepted orders can be marked as ready");
        }
        this.status = OrderStatus.READY;
        this.updatedAt = LocalDateTime.now();
    }


    public OrderId getId() {
        return id;
    }

    public UUID getRestaurantId() {
        return restaurantId;
    }

    public CustomerId getCustomerId() {
        return customerId;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public String getRejectionReason() {
        return rejectionReason;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public List<Object> getUncommittedEvents() {
        return uncommittedEvents;
    }
}
