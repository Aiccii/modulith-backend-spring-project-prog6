package be.kdg.backend.restaurant.adapters.in.response.pricerange;

import java.util.List;
import java.util.UUID;

public record PriceRangeHistoryResponse(
        UUID restaurantId,
        List<PriceRangeHistoryDto> history
) {}
