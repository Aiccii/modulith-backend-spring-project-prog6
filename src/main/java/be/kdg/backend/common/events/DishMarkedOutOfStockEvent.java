package be.kdg.backend.common.events;

import java.time.LocalDateTime;
import java.util.UUID;

public record DishMarkedOutOfStockEvent(UUID uuid, EventCatalogue eventCatalogue, LocalDateTime eventPit, UUID restaurantId, UUID dishId) implements DomainEvent {

    public DishMarkedOutOfStockEvent(UUID restaurantId, UUID dishId) {
        this(UUID.randomUUID(), EventCatalogue.DISH_OUT_OF_STOCK, LocalDateTime.now(), restaurantId, dishId);
    }
}

