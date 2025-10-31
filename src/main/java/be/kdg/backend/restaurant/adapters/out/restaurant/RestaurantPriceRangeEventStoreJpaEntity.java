package be.kdg.backend.restaurant.adapters.out.restaurant;

import be.kdg.backend.restaurant.domain.restaurant.PriceRange;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;


@Entity
@Table(name = "restaurant_price_range_event_store", schema = "kdg_restaurants")
public class RestaurantPriceRangeEventStoreJpaEntity {

    @Id
    private UUID eventId;

    @Column(name = "restaurant_id", nullable = false)
    private UUID restaurantId;

    @Column(name = "event_type", nullable = false, length = 50)
    private String eventType; // PRICE_RANGE_INCREASED, PRICE_RANGE_DECREASED

    @Enumerated(EnumType.STRING)
    @Column(name = "old_price_range")
    private PriceRange oldPriceRange;

    @Enumerated(EnumType.STRING)
    @Column(name = "new_price_range", nullable = false)
    private PriceRange newPriceRange;

    @Column(name = "average_dish_price", nullable = false, precision = 10, scale = 2)
    private BigDecimal averageDishPrice;

    @Column(name = "occurred_at", nullable = false)
    private LocalDateTime occurredAt;

    @Column(name = "reason", length = 500)
    private String reason; // Why did the price range change? (e.g., "New dish added", "Criteria adjusted")

    public RestaurantPriceRangeEventStoreJpaEntity() {
    }

    public RestaurantPriceRangeEventStoreJpaEntity(UUID eventId, UUID restaurantId, String eventType,
                                                   PriceRange oldPriceRange, PriceRange newPriceRange,
                                                   BigDecimal averageDishPrice, LocalDateTime occurredAt,
                                                   String reason) {
        this.eventId = eventId;
        this.restaurantId = restaurantId;
        this.eventType = eventType;
        this.oldPriceRange = oldPriceRange;
        this.newPriceRange = newPriceRange;
        this.averageDishPrice = averageDishPrice;
        this.occurredAt = occurredAt;
        this.reason = reason;
    }

    // Getters and Setters
    public UUID getEventId() {
        return eventId;
    }

    public void setEventId(UUID eventId) {
        this.eventId = eventId;
    }

    public UUID getRestaurantId() {
        return restaurantId;
    }

    public void setRestaurantId(UUID restaurantId) {
        this.restaurantId = restaurantId;
    }

    public String getEventType() {
        return eventType;
    }

    public void setEventType(String eventType) {
        this.eventType = eventType;
    }

    public PriceRange getOldPriceRange() {
        return oldPriceRange;
    }

    public void setOldPriceRange(PriceRange oldPriceRange) {
        this.oldPriceRange = oldPriceRange;
    }

    public PriceRange getNewPriceRange() {
        return newPriceRange;
    }

    public void setNewPriceRange(PriceRange newPriceRange) {
        this.newPriceRange = newPriceRange;
    }

    public BigDecimal getAverageDishPrice() {
        return averageDishPrice;
    }

    public void setAverageDishPrice(BigDecimal averageDishPrice) {
        this.averageDishPrice = averageDishPrice;
    }

    public LocalDateTime getOccurredAt() {
        return occurredAt;
    }

    public void setOccurredAt(LocalDateTime occurredAt) {
        this.occurredAt = occurredAt;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }
}
