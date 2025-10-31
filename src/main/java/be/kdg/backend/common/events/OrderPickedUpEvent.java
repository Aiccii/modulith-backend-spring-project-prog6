package be.kdg.backend.common.events;

import org.springframework.modulith.events.Externalized;

import java.time.LocalDateTime;
import java.util.UUID;

@Externalized("restaurant.exchange::#{'delivery.' + #this.restaurantId() + '.order.pickedup.v1'}")
public record OrderPickedUpEvent(
        UUID eventId,
        LocalDateTime occurredAt,
        UUID restaurantId,
        UUID orderId
) implements DomainEvent {

    // constructor for creating new events
    public OrderPickedUpEvent(UUID restaurantId, UUID orderId) {
        this(UUID.randomUUID(), LocalDateTime.now(), restaurantId, orderId);
    }

    @Override
    public UUID uuid() {
        return eventId;
    }

    @Override
    public EventCatalogue eventCatalogue() {
        return EventCatalogue.ORDER_PICKED_UP;
    }

    @Override
    public LocalDateTime eventPit() {
        return occurredAt;
    }
}
