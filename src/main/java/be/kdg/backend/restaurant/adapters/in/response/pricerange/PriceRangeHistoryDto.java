package be.kdg.backend.restaurant.adapters.in.response.pricerange;

import be.kdg.backend.restaurant.domain.restaurant.PriceRange;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public record PriceRangeHistoryDto(
        UUID eventId,
        String eventType,
        PriceRange oldPriceRange,
        PriceRange newPriceRange,
        BigDecimal averageDishPrice,
        LocalDateTime occurredAt,
        String reason
) {}
