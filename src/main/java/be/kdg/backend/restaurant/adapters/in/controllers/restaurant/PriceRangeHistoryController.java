package be.kdg.backend.restaurant.adapters.in.controllers.restaurant;

import be.kdg.backend.restaurant.adapters.in.request.pricerange.AdjustCriteriaRequest;
import be.kdg.backend.restaurant.adapters.in.response.pricerange.*;
import be.kdg.backend.restaurant.domain.restaurant.PriceRange;
import be.kdg.backend.restaurant.domain.restaurant.PriceRangeCriteria;
import be.kdg.backend.restaurant.domain.restaurant.PriceRangeHistoryEvent;
import be.kdg.backend.restaurant.ports.out.restaurant.LoadPriceRangeHistoryPort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;


@RestController
@RequestMapping("/api/price-ranges")
public class PriceRangeHistoryController {

    // price range controller, not done


    private final LoadPriceRangeHistoryPort loadPriceRangeHistoryPort;

    public PriceRangeHistoryController(LoadPriceRangeHistoryPort loadPriceRangeHistoryPort) {
        this.loadPriceRangeHistoryPort = loadPriceRangeHistoryPort;
    }

    // Story 26: price range evolution history for a specific restaurant.
    @GetMapping("/history/{restaurantId}")
    public ResponseEntity<PriceRangeHistoryResponse> getRestaurantPriceRangeHistory(
            @PathVariable UUID restaurantId) {

        List<PriceRangeHistoryEvent> history = loadPriceRangeHistoryPort.loadHistoryForRestaurant(restaurantId);

        List<PriceRangeHistoryDto> historyDtos = history.stream()
                .map(event -> new PriceRangeHistoryDto(
                        event.eventId(),
                        event.eventType(),
                        event.oldPriceRange(),
                        event.newPriceRange(),
                        event.averageDishPrice(),
                        event.occurredAt(),
                        event.reason()
                ))
                .collect(Collectors.toList());

        return ResponseEntity.ok(new PriceRangeHistoryResponse(restaurantId, historyDtos));
    }

    // Story 32, not done
    @PostMapping("/history/{restaurantId}/recalculate")
    public ResponseEntity<RecalculatedHistoryResponse> recalculateWithNewCriteria(
            @PathVariable UUID restaurantId,
            @RequestBody AdjustCriteriaRequest request) {

        // new criteria
        PriceRangeCriteria newCriteria = new PriceRangeCriteria(
                request.cheapMaxPrice(),
                request.regularMaxPrice(),
                request.expensiveMaxPrice()
        );

        // loads historical events
        List<PriceRangeHistoryEvent> history = loadPriceRangeHistoryPort.loadHistoryForRestaurant(restaurantId);

        // recalculates with new criteria
        List<RecalculatedPriceRangeDto> recalculatedHistory = history.stream()
                .map(event -> {
                    PriceRange recalculatedRange = event.recalculateWithCriteria(newCriteria);
                    return new RecalculatedPriceRangeDto(
                            event.occurredAt(),
                            event.averageDishPrice(),
                            event.newPriceRange(),  // original price range
                            recalculatedRange        // recalculated with new criteria
                    );
                })
                .collect(Collectors.toList());

        return ResponseEntity.ok(new RecalculatedHistoryResponse(
                restaurantId,
                newCriteria,
                recalculatedHistory
        ));
    }

    // current price range criteria (default or custom).
    @GetMapping("/criteria")
    public ResponseEntity<PriceRangeCriteriaDto> getCurrentCriteria() {
        PriceRangeCriteria criteria = PriceRangeCriteria.DEFAULT;
        return ResponseEntity.ok(new PriceRangeCriteriaDto(
                criteria.getCheapMaxPrice(),
                criteria.getRegularMaxPrice(),
                criteria.getExpensiveMaxPrice()
        ));
    }
}
