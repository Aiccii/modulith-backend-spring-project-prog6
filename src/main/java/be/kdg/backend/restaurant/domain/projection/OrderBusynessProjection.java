package be.kdg.backend.restaurant.domain.projection;

import java.time.LocalDateTime;
import java.util.UUID;


public class OrderBusynessProjection {
    // TODO no domain events

    private UUID restaurantId;
    private int ordersNotReadyCount;
    private int totalActiveOrdersCount;
    private LocalDateTime lastUpdated;

    public OrderBusynessProjection(UUID restaurantId, int ordersNotReadyCount, int totalActiveOrdersCount, LocalDateTime lastUpdated) {
        this.restaurantId = restaurantId;
        this.ordersNotReadyCount = ordersNotReadyCount;
        this.totalActiveOrdersCount = totalActiveOrdersCount;
        this.lastUpdated = lastUpdated;
    }

    public OrderBusynessProjection incrementOrdersNotReady() {
        this.ordersNotReadyCount++;
        this.totalActiveOrdersCount++;
        this.lastUpdated = LocalDateTime.now();
        return this;
    }

    public OrderBusynessProjection decrementOrdersNotReady() {
        this.ordersNotReadyCount--;
        this.lastUpdated = LocalDateTime.now();
        return this;
    }

    public OrderBusynessProjection decrementActiveOrders() {
        this.totalActiveOrdersCount--;
        this.lastUpdated = LocalDateTime.now();
        return this;
    }

    public double getBusynessFactor() {
        return ordersNotReadyCount == 0 ? 1.0 : 1.0 + (ordersNotReadyCount * 0.1);
    }

    public UUID getRestaurantId() {
        return restaurantId;
    }

    public int getOrdersNotReadyCount() {
        return ordersNotReadyCount;
    }

    public int getTotalActiveOrdersCount() {
        return totalActiveOrdersCount;
    }

    public LocalDateTime getLastUpdated() {
        return lastUpdated;
    }

    @Override
    public String toString() {
        return "OrderBusynessProjection{" +
                "restaurantId=" + restaurantId +
                ", ordersNotReadyCount=" + ordersNotReadyCount +
                ", totalActiveOrdersCount=" + totalActiveOrdersCount +
                ", busynessFactor=" + getBusynessFactor() +
                ", lastUpdated=" + lastUpdated +
                '}';
    }
}
