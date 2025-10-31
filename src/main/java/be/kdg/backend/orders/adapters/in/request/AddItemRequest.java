package be.kdg.backend.orders.adapters.in.request;

import java.math.BigDecimal;
import java.util.UUID;

public record AddItemRequest(
        UUID dishId,
        String dishName,
        BigDecimal pricePerItem,
        int quantity
) {}
