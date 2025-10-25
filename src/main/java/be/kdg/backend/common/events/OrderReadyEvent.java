package be.kdg.backend.common.events;

import org.springframework.modulith.events.Externalized;

import java.time.LocalDateTime;
import java.util.UUID;

@Externalized("restaurant.exchange::#{'restaurant.' + #this.orderId() + '.order.ready'}")
public record OrderReadyEvent(
        UUID uuid,
        EventCatalogue eventCatalogue,
        LocalDateTime eventPit,
        UUID orderId,
        UUID restaurantId
) implements DomainEvent {

    public OrderReadyEvent(UUID orderId, UUID restaurantId) {
        this(UUID.randomUUID(), EventCatalogue.ORDER_READY, LocalDateTime.now(), orderId, restaurantId);
    }
}
