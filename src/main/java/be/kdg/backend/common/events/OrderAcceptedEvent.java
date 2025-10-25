package be.kdg.backend.common.events;

import org.springframework.modulith.events.Externalized;

import java.time.LocalDateTime;
import java.util.UUID;


@Externalized("restaurant.exchange::#{'restaurant.' + #this.orderId() + '.order.accepted'}")
public record OrderAcceptedEvent(
        UUID uuid,
        EventCatalogue eventCatalogue,
        LocalDateTime eventPit,
        UUID orderId,
        UUID restaurantId
) implements DomainEvent {


    public OrderAcceptedEvent(UUID orderId, UUID restaurantId) {
        this(UUID.randomUUID(), EventCatalogue.ORDER_ACCEPTED, LocalDateTime.now(), orderId, restaurantId);
    }


}
