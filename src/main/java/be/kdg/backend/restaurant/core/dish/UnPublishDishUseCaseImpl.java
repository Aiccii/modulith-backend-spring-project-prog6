package be.kdg.backend.restaurant.core.dish;

import be.kdg.backend.common.events.DishUnpublishedEvent;
import be.kdg.backend.restaurant.adapters.out.dish.DishJpaEntity;
import be.kdg.backend.restaurant.adapters.out.dish.DishJpaRepository;
import be.kdg.backend.restaurant.adapters.out.restaurant.RestaurantJpaRepository;
import be.kdg.backend.restaurant.domain.dish.Dish;
import be.kdg.backend.restaurant.domain.dish.DishId;
import be.kdg.backend.restaurant.domain.restaurant.RestaurantId;
import be.kdg.backend.restaurant.ports.in.dish.PublishDishCommand;
import be.kdg.backend.restaurant.ports.in.dish.PublishDishUseCase;
import be.kdg.backend.restaurant.ports.in.dish.UnPublishDishCommand;
import be.kdg.backend.restaurant.ports.in.dish.UnPublishDishUseCase;
import be.kdg.backend.restaurant.ports.out.dish.LoadDishPort;
import be.kdg.backend.restaurant.ports.out.dish.UpdateDishPort;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Slf4j
@Service
public class UnPublishDishUseCaseImpl implements UnPublishDishUseCase {


    private final UpdateDishPort updateDishPort;
    private final LoadDishPort loadDishPort;
    private final RestaurantJpaRepository restaurantRepository;
    private final ApplicationEventPublisher eventPublisher;


    public UnPublishDishUseCaseImpl(UpdateDishPort updateDishPort, LoadDishPort loadDishPort, RestaurantJpaRepository restaurantRepository, ApplicationEventPublisher eventPublisher) {
        this.updateDishPort = updateDishPort;
        this.loadDishPort = loadDishPort;
        this.restaurantRepository = restaurantRepository;
        this.eventPublisher = eventPublisher;
    }

    /**
     * @param unPublishDishCommand
     * @return
     */
    @Override
    public Dish unPublishDish(UnPublishDishCommand unPublishDishCommand) {
        Dish dish = loadDishPort.loadById(unPublishDishCommand
                .dishId()).orElseThrow(() -> new IllegalArgumentException("Dish not found"));

        if (dish.getRestaurantId().equals(unPublishDishCommand.restaurantId())) {
            dish.unpublish();
            updateDishPort.update(new Dish(
                    dish.getDishId(),
                    dish.getName(),
                    dish.getDishType(),
                    dish.getFoodTags(),
                    dish.getDescription(),
                    dish.getPrice(),
                    dish.getImageUrl(),
                    dish.getDishVisibility(),
                    dish.getRestaurantId()
            ));

            // Publish event for projection
            eventPublisher.publishEvent(new DishUnpublishedEvent(
                    unPublishDishCommand.restaurantId().uuid(),
                    unPublishDishCommand.dishId().uuid()
            ));
            log.info("Published DishUnpublishedEvent for restaurant {} and dish {}",
                    unPublishDishCommand.restaurantId().uuid(), unPublishDishCommand.dishId().uuid());
        }else {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Dish does not belong to this restaurant");
        }

        return dish;
    }
}
