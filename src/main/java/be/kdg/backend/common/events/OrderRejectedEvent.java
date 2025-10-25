package be.kdg.backend.common.events;

import org.springframework.modulith.events.Externalized;

import java.time.LocalDateTime;
import java.util.UUID;

@Externalized("restaurant.exchange::#{'restaurant.' + #this.orderId() + '.order.rejected'}")
public record OrderRejectedEvent(
        UUID uuid,
        EventCatalogue eventCatalogue,
        LocalDateTime eventPit,
        UUID orderId,
        UUID restaurantId,
        String rejectionReason
) implements DomainEvent {

    public OrderRejectedEvent(UUID orderId, UUID restaurantId, String rejectionReason) {
        this(UUID.randomUUID(), EventCatalogue.ORDER_REJECTED, LocalDateTime.now(), orderId, restaurantId, rejectionReason);
    }
}
