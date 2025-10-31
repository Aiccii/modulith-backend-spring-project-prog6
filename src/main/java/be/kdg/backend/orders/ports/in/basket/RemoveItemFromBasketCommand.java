package be.kdg.backend.orders.ports.in.basket;

import java.util.UUID;

public record RemoveItemFromBasketCommand(
        String sessionId,
        UUID dishId
) {}
