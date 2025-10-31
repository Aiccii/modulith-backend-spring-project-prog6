package be.kdg.backend.restaurant.adapters.in.response.pricerange;

import be.kdg.backend.restaurant.domain.restaurant.PriceRange;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record RecalculatedPriceRangeDto(
        LocalDateTime timestamp,
        BigDecimal averageDishPrice,
        PriceRange originalPriceRange,
        PriceRange recalculatedPriceRange
) {}
