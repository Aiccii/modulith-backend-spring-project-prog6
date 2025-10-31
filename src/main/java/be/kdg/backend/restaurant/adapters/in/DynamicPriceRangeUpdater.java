package be.kdg.backend.restaurant.adapters.in;

import be.kdg.backend.common.events.DishMarkedOutOfStockEvent;
import be.kdg.backend.common.events.DishPublishedEvent;
import be.kdg.backend.common.events.DishUnpublishedEvent;
import be.kdg.backend.restaurant.core.pricerange.PriceRangeCalculatorService;
import be.kdg.backend.restaurant.domain.restaurant.PriceRange;
import be.kdg.backend.restaurant.domain.restaurant.PriceRangeHistoryEvent;
import be.kdg.backend.restaurant.domain.restaurant.Restaurant;
import be.kdg.backend.restaurant.domain.restaurant.RestaurantId;
import be.kdg.backend.restaurant.ports.in.restaurant.UpdateRestaurantPriceRangeCommand;
import be.kdg.backend.restaurant.ports.in.restaurant.UpdateRestaurantPriceRangeUseCase;
import be.kdg.backend.restaurant.ports.out.restaurant.LoadRestaurantsPort;
import be.kdg.backend.restaurant.ports.out.restaurant.SavePriceRangeEventPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;


@Component
public class DynamicPriceRangeUpdater {

    private static final Logger log = LoggerFactory.getLogger(DynamicPriceRangeUpdater.class);

    private final PriceRangeCalculatorService priceRangeCalculator;
    private final LoadRestaurantsPort loadRestaurantsPort;
    private final SavePriceRangeEventPort savePriceRangeEventPort;
    private final UpdateRestaurantPriceRangeUseCase updateRestaurantPriceRangeUseCase;

    public DynamicPriceRangeUpdater(PriceRangeCalculatorService priceRangeCalculator,
                                   LoadRestaurantsPort loadRestaurantsPort,
                                   SavePriceRangeEventPort savePriceRangeEventPort,
                                   UpdateRestaurantPriceRangeUseCase updateRestaurantPriceRangeUseCase) {
        this.priceRangeCalculator = priceRangeCalculator;
        this.loadRestaurantsPort = loadRestaurantsPort;
        this.savePriceRangeEventPort = savePriceRangeEventPort;
        this.updateRestaurantPriceRangeUseCase = updateRestaurantPriceRangeUseCase;
    }

    @EventListener
    @Transactional
    public void onDishPublished(DishPublishedEvent event) {
        log.debug("Dish published event received for restaurant {}, recalculating price range",
                 event.restaurantId());
        recalculatePriceRange(RestaurantId.of(event.restaurantId()), "Dish published");
    }

    @EventListener
    @Transactional
    public void onDishUnpublished(DishUnpublishedEvent event) {
        log.debug("Dish unpublished event received for restaurant {}, recalculating price range",
                 event.restaurantId());
        recalculatePriceRange(RestaurantId.of(event.restaurantId()), "Dish unpublished");
    }

    @EventListener
    @Transactional
    public void onDishMarkedOutOfStock(DishMarkedOutOfStockEvent event) {
        log.debug("Dish marked out of stock event received for restaurant {}, recalculating price range",
                 event.restaurantId());
        recalculatePriceRange(RestaurantId.of(event.restaurantId()), "Dish marked out of stock");
    }

    private void recalculatePriceRange(RestaurantId restaurantId, String reason) {
        // load restaurant to get current price range
        Restaurant restaurant = loadRestaurantsPort.findById(restaurantId)
                .orElseThrow(() -> new IllegalArgumentException("Restaurant not found: " + restaurantId));

        PriceRange oldPriceRange = restaurant.getPriceRange();

        // calculate new price range based on current published dishes
        PriceRange newPriceRange = priceRangeCalculator.calculatePriceRange(restaurantId);

        // update if price range changed
        if (oldPriceRange != newPriceRange) {
            // update the restaurant entity
            updateRestaurantPriceRangeUseCase.updatePriceRange(
                    new UpdateRestaurantPriceRangeCommand(restaurantId, newPriceRange)
            );

            // saves history event for event sourcing
            BigDecimal averagePrice = priceRangeCalculator.getAverageDishPrice(restaurantId);

            PriceRangeHistoryEvent historyEvent = new PriceRangeHistoryEvent(
                    UUID.randomUUID(),
                    restaurantId.uuid(),
                    determinePriceRangeChangeType(oldPriceRange, newPriceRange),
                    oldPriceRange,
                    newPriceRange,
                    averagePrice,
                    LocalDateTime.now(),
                    reason + " - automatic price range update"
            );

            savePriceRangeEventPort.savePriceRangeEvent(historyEvent);

            log.info("Price range updated for restaurant {}: {} → {} (avg price: €{})",
                    restaurantId.uuid(),
                    oldPriceRange,
                    newPriceRange,
                    averagePrice);
        } else {
            log.debug("Price range unchanged for restaurant {}: {}",
                     restaurantId.uuid(),
                     newPriceRange);
        }
    }

    private String determinePriceRangeChangeType(PriceRange oldRange, PriceRange newRange) {
        if (oldRange == null) {
            return "PRICE_RANGE_INITIALIZED";
        }

        int oldOrdinal = oldRange.ordinal();
        int newOrdinal = newRange.ordinal();

        if (newOrdinal > oldOrdinal) {
            return "PRICE_RANGE_INCREASE";
        } else if (newOrdinal < oldOrdinal) {
            return "PRICE_RANGE_DECREASE";
        } else {
            return "PRICE_RANGE_UNCHANGED";
        }
    }
}
