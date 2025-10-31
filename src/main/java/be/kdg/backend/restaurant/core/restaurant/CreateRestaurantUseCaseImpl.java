package be.kdg.backend.restaurant.core.restaurant;

import be.kdg.backend.restaurant.domain.owner.Owner;
import be.kdg.backend.restaurant.domain.restaurant.PriceRange;
import be.kdg.backend.restaurant.domain.restaurant.PriceRangeHistoryEvent;
import be.kdg.backend.restaurant.domain.restaurant.Restaurant;
import be.kdg.backend.restaurant.domain.restaurant.RestaurantId;
import be.kdg.backend.restaurant.ports.in.restaurant.CreateRestaurantCommand;
import be.kdg.backend.restaurant.ports.in.restaurant.CreateRestaurantUseCase;
import be.kdg.backend.restaurant.ports.out.owner.LoadOwnerPort;
import be.kdg.backend.restaurant.ports.out.owner.UpdateOwnerPort;
import be.kdg.backend.restaurant.ports.out.restaurant.CreateRestaurantPort;
import be.kdg.backend.restaurant.ports.out.restaurant.LoadRestaurantsPort;
import be.kdg.backend.restaurant.ports.out.restaurant.SavePriceRangeEventPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class CreateRestaurantUseCaseImpl implements CreateRestaurantUseCase {

    private final Logger log = LoggerFactory.getLogger(CreateRestaurantUseCaseImpl.class);


    private final CreateRestaurantPort createRestaurantPort;
    private final LoadRestaurantsPort loadRestaurantsPort;
    private final UpdateOwnerPort updateOwnerPort;
    private final LoadOwnerPort loadOwnerPort;
    private final SavePriceRangeEventPort savePriceRangeEventPort;

    public CreateRestaurantUseCaseImpl(CreateRestaurantPort createRestaurantPort, LoadRestaurantsPort loadRestaurantsPort, UpdateOwnerPort updateOwnerPort, LoadOwnerPort loadOwnerPort, SavePriceRangeEventPort savePriceRangeEventPort) {
        this.createRestaurantPort = createRestaurantPort;
        this.loadRestaurantsPort = loadRestaurantsPort;
        this.updateOwnerPort = updateOwnerPort;
        this.loadOwnerPort = loadOwnerPort;
        this.savePriceRangeEventPort = savePriceRangeEventPort;
    }


    /**
     * @param command
     * @return
     */
    @Override
    @Transactional
    public Restaurant createRestaurant(CreateRestaurantCommand command) {
        log.info("Creating restaurant {}", command);

        Owner owner = loadOwnerPort.loadById(command.ownerId())
                .orElseThrow(() -> new IllegalArgumentException("owner not found"));

        System.out.println(owner.getRestaurantId());
        if (owner.getRestaurantId().uuid() != null) {
            log.error("Owner {} already has a restaurant: {}", command.ownerId().uuid(), owner.getRestaurantId().uuid());
            throw new IllegalStateException("Owner already has a restaurant. Business rule: one owner = one restaurant.");
        }

        // Use provided priceRange or default to REGULAR if not specified
        PriceRange priceRange = command.restaurant().getPriceRange() != null
                ? command.restaurant().getPriceRange()
                : PriceRange.REGULAR;

        Restaurant restaurant = new Restaurant(
                RestaurantId.create(),
                command.restaurant().getName(),
                command.restaurant().getAddress(),
                command.restaurant().getEmail(),
                command.restaurant().getImageUrl(),
                command.restaurant().getCuisineType(),
                command.restaurant().getPreparationTimeInMinutes(),
                command.restaurant().getOpeningHoursSchedule(),
                priceRange
        );



        owner.setRestaurantId(restaurant.getId());

        updateOwnerPort.updateOwner(owner);

        Restaurant createdRestaurant = this.createRestaurantPort.create(restaurant);

        // initial price range history event for event sourcing
        PriceRangeHistoryEvent initialEvent = new PriceRangeHistoryEvent(
                UUID.randomUUID(),
                createdRestaurant.getId().uuid(),
                "RESTAURANT_CREATED",
                null,
                priceRange,
                BigDecimal.ZERO,
                LocalDateTime.now(),
                "Initial price range set when restaurant was created"
        );

        savePriceRangeEventPort.savePriceRangeEvent(initialEvent);
        log.info("Saved initial price range event for restaurant {}", createdRestaurant.getId().uuid());

        return createdRestaurant;
    }





}
