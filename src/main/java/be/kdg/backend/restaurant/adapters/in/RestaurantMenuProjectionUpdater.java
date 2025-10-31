package be.kdg.backend.restaurant.adapters.in;

import be.kdg.backend.common.events.DishMarkedOutOfStockEvent;
import be.kdg.backend.common.events.DishPublishedEvent;
import be.kdg.backend.common.events.DishUnpublishedEvent;
import be.kdg.backend.common.events.PriceRangeDecreaseEvent;
import be.kdg.backend.common.events.PriceRangeIncreaseEvent;
import be.kdg.backend.restaurant.domain.restaurant.RestaurantId;
import be.kdg.backend.restaurant.ports.in.projection.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.modulith.events.ApplicationModuleListener;
import org.springframework.stereotype.Component;

@Component
public class RestaurantMenuProjectionUpdater {

    private final Logger logger = LoggerFactory.getLogger(RestaurantMenuProjectionUpdater.class);
    private final RestaurantMenuProjector restaurantMenuProjector;

    public RestaurantMenuProjectionUpdater(RestaurantMenuProjector restaurantMenuProjector) {
        this.restaurantMenuProjector = restaurantMenuProjector;
    }

    @ApplicationModuleListener
    public void on(DishPublishedEvent event) {
        logger.info("Dish published event received: {}", event);
        restaurantMenuProjector.project(new DishPublishedProjectionCommand(RestaurantId.of(event.restaurantId())));
    }

    @ApplicationModuleListener
    public void on(DishUnpublishedEvent event) {
        logger.info("Dish unpublished event received: {}", event);
        restaurantMenuProjector.project(new DishUnpublishedProjectionCommand(RestaurantId.of(event.restaurantId())));
    }

    @ApplicationModuleListener
    public void on(DishMarkedOutOfStockEvent event) {
        logger.info("Dish marked out of stock event received: {}", event);
        restaurantMenuProjector.project(new DishMarkedOutOfStockProjectionCommand(RestaurantId.of(event.restaurantId())));
    }

    @ApplicationModuleListener
    public void on(PriceRangeIncreaseEvent event) {
        logger.info("Price range increase event received: {}", event);
        restaurantMenuProjector.project(new PriceRangeChangedProjectionCommand(
                RestaurantId.of(event.restaurantUUID()),
                event.priceRange()
        ));
    }

    @ApplicationModuleListener
    public void on(PriceRangeDecreaseEvent event) {
        logger.info("Price range decrease event received: {}", event);
        restaurantMenuProjector.project(new PriceRangeChangedProjectionCommand(
                RestaurantId.of(event.restaurantUUID()),
                event.priceRange()
        ));
    }
}

