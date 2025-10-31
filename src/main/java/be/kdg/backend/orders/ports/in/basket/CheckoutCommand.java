package be.kdg.backend.orders.ports.in.basket;

import be.kdg.backend.orders.domain.Address;

public record CheckoutCommand(
        String sessionId,
        String firstName,
        String lastName,
        String email,
        Address address
) {
}
