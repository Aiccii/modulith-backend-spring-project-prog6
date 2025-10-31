package be.kdg.backend.restaurant.adapters.out.projection;

import be.kdg.backend.restaurant.domain.projection.OrderBusynessProjection;
import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "order_busyness_projection", schema = "kdg_orders")
public class OrderBusynessProjectionJpaEntity {

    @Id
    private UUID restaurantId;

    @Column(nullable = false)
    private int ordersNotReadyCount;

    @Column(nullable = false)
    private int totalActiveOrdersCount;

    @Column(nullable = false)
    private LocalDateTime lastUpdated;

    public OrderBusynessProjectionJpaEntity() {
    }

    public OrderBusynessProjectionJpaEntity(UUID restaurantId, int ordersNotReadyCount, int totalActiveOrdersCount, LocalDateTime lastUpdated) {
        this.restaurantId = restaurantId;
        this.ordersNotReadyCount = ordersNotReadyCount;
        this.totalActiveOrdersCount = totalActiveOrdersCount;
        this.lastUpdated = lastUpdated;
    }

    public UUID getRestaurantId() {
        return restaurantId;
    }

    public void setRestaurantId(UUID restaurantId) {
        this.restaurantId = restaurantId;
    }

    public int getOrdersNotReadyCount() {
        return ordersNotReadyCount;
    }

    public void setOrdersNotReadyCount(int ordersNotReadyCount) {
        this.ordersNotReadyCount = ordersNotReadyCount;
    }

    public int getTotalActiveOrdersCount() {
        return totalActiveOrdersCount;
    }

    public void setTotalActiveOrdersCount(int totalActiveOrdersCount) {
        this.totalActiveOrdersCount = totalActiveOrdersCount;
    }

    public LocalDateTime getLastUpdated() {
        return lastUpdated;
    }

    public void setLastUpdated(LocalDateTime lastUpdated) {
        this.lastUpdated = lastUpdated;
    }

    public OrderBusynessProjection toDomain() {
        return new OrderBusynessProjection(
                this.restaurantId,
                this.ordersNotReadyCount,
                this.totalActiveOrdersCount,
                this.lastUpdated
        );
    }

    public static OrderBusynessProjectionJpaEntity fromDomain(OrderBusynessProjection projection) {
        return new OrderBusynessProjectionJpaEntity(
                projection.getRestaurantId(),
                projection.getOrdersNotReadyCount(),
                projection.getTotalActiveOrdersCount(),
                projection.getLastUpdated()
        );
    }
}
