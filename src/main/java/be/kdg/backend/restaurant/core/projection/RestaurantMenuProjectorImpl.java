package be.kdg.backend.restaurant.core.projection;

import be.kdg.backend.restaurant.domain.projection.RestaurantMenuProjection;
import be.kdg.backend.restaurant.domain.restaurant.PriceRange;
import be.kdg.backend.restaurant.domain.restaurant.Restaurant;
import be.kdg.backend.restaurant.ports.in.projection.*;
import be.kdg.backend.restaurant.ports.out.projection.LoadRestaurantMenuProjectionPort;
import be.kdg.backend.restaurant.ports.out.projection.UpdateRestaurantMenuProjectionPort;
import be.kdg.backend.restaurant.ports.out.restaurant.LoadRestaurantsPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class RestaurantMenuProjectorImpl implements RestaurantMenuProjector {

    private final Logger logger = LoggerFactory.getLogger(RestaurantMenuProjectorImpl.class);
    private final LoadRestaurantMenuProjectionPort loadProjectionPort;
    private final UpdateRestaurantMenuProjectionPort updateProjectionPort;
    private final LoadRestaurantsPort loadRestaurantsPort;

    public RestaurantMenuProjectorImpl(LoadRestaurantMenuProjectionPort loadProjectionPort,
                                       UpdateRestaurantMenuProjectionPort updateProjectionPort,
                                       LoadRestaurantsPort loadRestaurantsPort) {
        this.loadProjectionPort = loadProjectionPort;
        this.updateProjectionPort = updateProjectionPort;
        this.loadRestaurantsPort = loadRestaurantsPort;
    }

    @Override
    @Transactional
    public void project(DishPublishedProjectionCommand command) {
        RestaurantMenuProjection projection = loadProjectionPort.loadBy(command.restaurantId())
                .orElseGet(() -> createInitialProjection(command.restaurantId()));

        projection.incrementPublishedDishes();
        RestaurantMenuProjection updated = updateProjectionPort.update(projection);
        logger.info("Projected dish published: {}", updated);
    }

    @Override
    @Transactional
    public void project(DishUnpublishedProjectionCommand command) {
        RestaurantMenuProjection projection = loadProjectionPort.loadBy(command.restaurantId())
                .orElseGet(() -> createInitialProjection(command.restaurantId()));

        projection.decrementPublishedDishes();
        RestaurantMenuProjection updated = updateProjectionPort.update(projection);
        logger.info("Projected dish unpublished: {}", updated);
    }

    @Override
    @Transactional
    public void project(DishMarkedOutOfStockProjectionCommand command) {
        RestaurantMenuProjection projection = loadProjectionPort.loadBy(command.restaurantId())
                .orElseGet(() -> createInitialProjection(command.restaurantId()));

        projection.incrementOutOfStockDishes();
        RestaurantMenuProjection updated = updateProjectionPort.update(projection);
        logger.info("Projected dish marked out of stock: {}", updated);
    }

    @Override
    @Transactional
    public void project(PriceRangeChangedProjectionCommand command) {
        RestaurantMenuProjection projection = loadProjectionPort.loadBy(command.restaurantId())
                .orElseGet(() -> createInitialProjection(command.restaurantId()));

        projection.updatePriceRange(command.newPriceRange());
        RestaurantMenuProjection updated = updateProjectionPort.update(projection);
        logger.info("Projected price range changed: {}", updated);
    }

    private RestaurantMenuProjection createInitialProjection(be.kdg.backend.restaurant.domain.restaurant.RestaurantId restaurantId) {
        Restaurant restaurant = loadRestaurantsPort.findById(restaurantId)
                .orElseThrow(() -> new IllegalArgumentException("Restaurant not found: " + restaurantId));

        return new RestaurantMenuProjection(
                restaurantId,
                restaurant.getName(),
                0,
                0,
                0,
                PriceRange.CHEAP // Default price range
        );
    }
}
