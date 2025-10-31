package be.kdg.backend.restaurant.core.restaurant;

import be.kdg.backend.restaurant.adapters.out.restaurant.RestaurantJpaEntity;
import be.kdg.backend.restaurant.adapters.out.restaurant.RestaurantJpaRepository;
import be.kdg.backend.restaurant.domain.restaurant.Restaurant;
import be.kdg.backend.restaurant.ports.in.restaurant.UpdateRestaurantPriceRangeCommand;
import be.kdg.backend.restaurant.ports.in.restaurant.UpdateRestaurantPriceRangeUseCase;
import be.kdg.backend.restaurant.ports.out.restaurant.LoadRestaurantsPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@Transactional
public class UpdateRestaurantPriceRangeUseCaseImpl implements UpdateRestaurantPriceRangeUseCase {

    private static final Logger log = LoggerFactory.getLogger(UpdateRestaurantPriceRangeUseCaseImpl.class);

    private final RestaurantJpaRepository repository;
    private final LoadRestaurantsPort loadRestaurantsPort;

    public UpdateRestaurantPriceRangeUseCaseImpl(RestaurantJpaRepository repository,
                                                LoadRestaurantsPort loadRestaurantsPort) {
        this.repository = repository;
        this.loadRestaurantsPort = loadRestaurantsPort;
    }

    @Override
    public Restaurant updatePriceRange(UpdateRestaurantPriceRangeCommand command) {
        RestaurantJpaEntity entity = repository.findById(command.restaurantId().uuid())
                .orElseThrow(() -> new IllegalArgumentException("Restaurant not found"));

        entity.setPriceRange(command.newPriceRange());
        entity.setPriceRangeDate(LocalDateTime.now());

        repository.save(entity);

        log.info("Updated price range for restaurant {} to {}", 
                command.restaurantId().uuid(), 
                command.newPriceRange());

        return loadRestaurantsPort.findById(command.restaurantId())
                .orElseThrow(() -> new IllegalStateException("Restaurant disappeared after update"));
    }
}
