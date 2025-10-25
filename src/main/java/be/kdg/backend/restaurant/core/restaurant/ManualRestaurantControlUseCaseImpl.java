package be.kdg.backend.restaurant.core.restaurant;

import be.kdg.backend.restaurant.domain.restaurant.Restaurant;
import be.kdg.backend.restaurant.ports.in.restaurant.ClearManualOverrideCommand;
import be.kdg.backend.restaurant.ports.in.restaurant.ManualRestaurantControlUseCase;
import be.kdg.backend.restaurant.ports.in.restaurant.ManuallyCloseRestaurantCommand;
import be.kdg.backend.restaurant.ports.in.restaurant.ManuallyOpenRestaurantCommand;
import be.kdg.backend.restaurant.ports.out.restaurant.LoadRestaurantsPort;
import be.kdg.backend.restaurant.ports.out.restaurant.UpdateRestaurantsPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ManualRestaurantControlUseCaseImpl implements ManualRestaurantControlUseCase {

    private static final Logger log = LoggerFactory.getLogger(ManualRestaurantControlUseCaseImpl.class);

    private final LoadRestaurantsPort loadRestaurantsPort;
    private final UpdateRestaurantsPort updateRestaurantsPort;

    public ManualRestaurantControlUseCaseImpl(LoadRestaurantsPort loadRestaurantsPort, UpdateRestaurantsPort updateRestaurantsPort) {
        this.loadRestaurantsPort = loadRestaurantsPort;
        this.updateRestaurantsPort = updateRestaurantsPort;
    }

    @Override
    @Transactional
    public Restaurant manuallyOpen(ManuallyOpenRestaurantCommand command) {
        log.info("Manually opening restaurant {}", command.restaurantId());

        Restaurant restaurant = loadRestaurantsPort.findById(command.restaurantId())
                .orElseThrow(() -> new IllegalArgumentException("Restaurant not found: " + command.restaurantId()));

        restaurant.manuallyOpen();

        Restaurant updated = updateRestaurantsPort.update(restaurant);

        log.info("Restaurant {} manually opened", command.restaurantId());

        return updated;
    }

    @Override
    @Transactional
    public Restaurant manuallyClose(ManuallyCloseRestaurantCommand command) {
        log.info("Manually closing restaurant {}", command.restaurantId());

        Restaurant restaurant = loadRestaurantsPort.findById(command.restaurantId())
                .orElseThrow(() -> new IllegalArgumentException("Restaurant not found: " + command.restaurantId()));

        restaurant.manuallyClose();

        Restaurant updated = updateRestaurantsPort.update(restaurant);

        log.info("Restaurant {} manually closed", command.restaurantId());

        return updated;
    }

    @Override
    @Transactional
    public Restaurant clearManualOverride(ClearManualOverrideCommand command) {
        log.info("Clearing manual override for restaurant {}", command.restaurantId());

        Restaurant restaurant = loadRestaurantsPort.findById(command.restaurantId())
                .orElseThrow(() -> new IllegalArgumentException("Restaurant not found: " + command.restaurantId()));

        restaurant.clearManualOverride();

        Restaurant updated = updateRestaurantsPort.update(restaurant);

        log.info("Manual override cleared for restaurant {}", command.restaurantId());

        return updated;
    }
}
