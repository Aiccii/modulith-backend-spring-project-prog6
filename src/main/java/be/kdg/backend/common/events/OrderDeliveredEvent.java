package be.kdg.backend.common.events;

import org.springframework.modulith.events.Externalized;

import java.time.LocalDateTime;
import java.util.UUID;

// Externalized to RabbitMQ: delivery service consumes this to know order was delivered
@Externalized("restaurant.exchange::#{'delivery.' + #this.restaurantId() + '.order.delivered.v1'}")
public record OrderDeliveredEvent(
        UUID eventId,
        LocalDateTime occurredAt,
        UUID restaurantId,
        UUID orderId
) implements DomainEvent {

    // constructor for creating new events
    public OrderDeliveredEvent(UUID restaurantId, UUID orderId) {
        this(UUID.randomUUID(), LocalDateTime.now(), restaurantId, orderId);
    }

    @Override
    public UUID uuid() {
        return eventId;
    }

    @Override
    public EventCatalogue eventCatalogue() {
        return EventCatalogue.ORDER_DELIVERED;
    }

    @Override
    public LocalDateTime eventPit() {
        return occurredAt;
    }
}
