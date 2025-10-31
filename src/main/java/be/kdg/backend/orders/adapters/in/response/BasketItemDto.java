package be.kdg.backend.orders.adapters.in.response;

import java.math.BigDecimal;
import java.util.UUID;

public record BasketItemDto(
        UUID dishId,
        String dishName,
        BigDecimal pricePerItem,
        int quantity,
        BigDecimal totalPrice
) {}
