package be.kdg.backend.common.events;

import java.time.LocalDateTime;
import java.util.UUID;

public record DishUnpublishedEvent(UUID uuid, EventCatalogue eventCatalogue, LocalDateTime eventPit, UUID restaurantId, UUID dishId) implements DomainEvent {

    public DishUnpublishedEvent(UUID restaurantId, UUID dishId) {
        this(UUID.randomUUID(), EventCatalogue.DISH_UNPUBLISHED, LocalDateTime.now(), restaurantId, dishId);
    }
}

