package be.kdg.backend.restaurant.adapters.in;

import be.kdg.backend.common.events.PriceRangeDecreaseEvent;
import be.kdg.backend.common.events.PriceRangeIncreaseEvent;
import be.kdg.backend.restaurant.domain.restaurant.PriceRangeHistoryEvent;
import be.kdg.backend.restaurant.ports.out.restaurant.SavePriceRangeEventPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.modulith.events.ApplicationModuleListener;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;


@Component
public class PriceRangeEventStoreListener {

    private static final Logger log = LoggerFactory.getLogger(PriceRangeEventStoreListener.class);
    private final SavePriceRangeEventPort savePriceRangeEventPort;

    public PriceRangeEventStoreListener(SavePriceRangeEventPort savePriceRangeEventPort) {
        this.savePriceRangeEventPort = savePriceRangeEventPort;
    }

    @ApplicationModuleListener
    public void on(PriceRangeIncreaseEvent event) {
        log.info("Price range increased event received for restaurant {}: new range = {}",
                event.restaurantUUID(), event.priceRange());

        // TODO: Calculate actual average dish price for the restaurant
        BigDecimal averageDishPrice = calculateAverageDishPrice(event.restaurantUUID());

        PriceRangeHistoryEvent historyEvent = new PriceRangeHistoryEvent(
                event.uuid(),
                event.restaurantUUID(),
                "PRICE_RANGE_INCREASED",
                null,  // oldPriceRange - would need to track previous state
                event.priceRange(),
                averageDishPrice,
                event.eventPit(),
                "Price range increased due to menu changes"
        );

        savePriceRangeEventPort.savePriceRangeEvent(historyEvent);
        log.info("Price range increase event saved to event store for restaurant {}", event.restaurantUUID());
    }

    @ApplicationModuleListener
    public void on(PriceRangeDecreaseEvent event) {
        log.info("Price range decreased event received for restaurant {}: new range = {}",
                event.restaurantUUID(), event.priceRange());

        BigDecimal averageDishPrice = calculateAverageDishPrice(event.restaurantUUID());

        PriceRangeHistoryEvent historyEvent = new PriceRangeHistoryEvent(
                event.uuid(),
                event.restaurantUUID(),
                "PRICE_RANGE_DECREASED",
                null,
                event.priceRange(),
                averageDishPrice,
                event.eventPit(),
                "Price range decreased due to menu changes"
        );

        savePriceRangeEventPort.savePriceRangeEvent(historyEvent);
        log.info("Price range decrease event saved to event store for restaurant {}", event.restaurantUUID());
    }


    // TODO: Implement actual average dish price calculation.

    private BigDecimal calculateAverageDishPrice(java.util.UUID restaurantId) {
        return new BigDecimal("25.00");
    }
}
