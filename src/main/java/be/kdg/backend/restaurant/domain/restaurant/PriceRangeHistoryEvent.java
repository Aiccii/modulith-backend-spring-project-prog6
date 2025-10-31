package be.kdg.backend.restaurant.domain.restaurant;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;


public record PriceRangeHistoryEvent(
        UUID eventId,
        UUID restaurantId,
        String eventType,
        PriceRange oldPriceRange,
        PriceRange newPriceRange,
        BigDecimal averageDishPrice,
        LocalDateTime occurredAt,
        String reason
) {
    /**
     * the above is a domain model representing a historical price range change event.
     * Used for reconstructing price range evolution over time (Story 26).
     */


    /**
     * Recalculates what the price range SHOULD have been at this point in time
     * given the current price range criteria.
     */
    public PriceRange recalculateWithCriteria(PriceRangeCriteria criteria) {
        return criteria.determinePriceRange(averageDishPrice);
    }
}
