package be.kdg.backend.restaurant.adapters.in.response.pricerange;

import java.math.BigDecimal;

public record PriceRangeCriteriaDto(
        BigDecimal cheapMaxPrice,
        BigDecimal regularMaxPrice,
        BigDecimal expensiveMaxPrice
) {}
