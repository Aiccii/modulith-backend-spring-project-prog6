package be.kdg.backend.common.events;

import be.kdg.backend.restaurant.domain.restaurant.PriceRange;

import java.time.LocalDateTime;
import java.util.UUID;

public record PriceRangeDecreaseEvent(UUID uuid, EventCatalogue eventCatalogue, LocalDateTime eventPit, UUID restaurantUUID, PriceRange priceRange) implements DomainEvent {

    public PriceRangeDecreaseEvent(UUID restaurant, PriceRange priceRange) {
        this(UUID.randomUUID(), EventCatalogue.PRICE_DECREASE, LocalDateTime.now(), restaurant, priceRange);
    }

}



