package be.kdg.backend.common.events;

import java.time.LocalDateTime;
import java.util.UUID;

public record DishPublishedEvent(UUID uuid, EventCatalogue eventCatalogue, LocalDateTime eventPit, UUID restaurantId, UUID dishId) implements DomainEvent {

    public DishPublishedEvent(UUID restaurantId, UUID dishId) {
        this(UUID.randomUUID(), EventCatalogue.DISH_PUBLISHED, LocalDateTime.now(), restaurantId, dishId);
    }
}

