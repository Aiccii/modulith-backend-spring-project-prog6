package be.kdg.backend.restaurant.adapters.out.restaurant;

import be.kdg.backend.restaurant.domain.restaurant.PriceRange;
import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "restaurant_events", schema = "kdg_restaurants")
public class RestaurantEventJpaEntity {

    @Id
    private UUID id;

    private LocalDateTime date;

    private String eventType;

    private UUID restaurantId;

    private PriceRange priceRange;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "restaurant_uuid", updatable = false)
    private RestaurantJpaEntity restaurant;

    public RestaurantEventJpaEntity() {
    }

    public RestaurantEventJpaEntity(UUID id, LocalDateTime date, String eventType, UUID restaurantId, PriceRange priceRange, RestaurantJpaEntity restaurant) {
        this.id = id;
        this.date = date;
        this.eventType = eventType;
        this.restaurantId = restaurantId;
        this.priceRange = priceRange;
        this.restaurant = restaurant;
    }


    public UUID getId() {
        return id;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public String getEventType() {
        return eventType;
    }

    public UUID getRestaurantId() {
        return restaurantId;
    }

    public PriceRange getPriceRange() {
        return priceRange;
    }

    public RestaurantJpaEntity getRestaurant() {
        return restaurant;
    }
}
