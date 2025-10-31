package be.kdg.backend.restaurant.adapters.in.response.pricerange;

import be.kdg.backend.restaurant.domain.restaurant.PriceRangeCriteria;

import java.util.List;
import java.util.UUID;

public record RecalculatedHistoryResponse(
        UUID restaurantId,
        PriceRangeCriteria newCriteria,
        List<RecalculatedPriceRangeDto> recalculatedHistory
) {}
