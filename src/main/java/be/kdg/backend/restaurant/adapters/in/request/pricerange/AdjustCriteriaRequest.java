package be.kdg.backend.restaurant.adapters.in.request.pricerange;

import java.math.BigDecimal;

public record AdjustCriteriaRequest(
        BigDecimal cheapMaxPrice,
        BigDecimal regularMaxPrice,
        BigDecimal expensiveMaxPrice
) {}
