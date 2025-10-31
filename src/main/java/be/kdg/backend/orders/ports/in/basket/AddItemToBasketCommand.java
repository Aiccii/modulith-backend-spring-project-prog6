package be.kdg.backend.orders.ports.in.basket;

import java.math.BigDecimal;
import java.util.UUID;

public record AddItemToBasketCommand(
        String sessionId,
        UUID restaurantId,
        UUID dishId,
        String dishName,
        BigDecimal pricePerItem,
        int quantity
) {}
