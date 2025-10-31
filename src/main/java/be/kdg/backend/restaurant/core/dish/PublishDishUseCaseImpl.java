package be.kdg.backend.restaurant.core.dish;

import be.kdg.backend.common.events.DishPublishedEvent;
import be.kdg.backend.restaurant.adapters.out.restaurant.RestaurantJpaRepository;
import be.kdg.backend.restaurant.domain.dish.*;
import be.kdg.backend.restaurant.ports.in.dish.PublishDishCommand;
import be.kdg.backend.restaurant.ports.in.dish.PublishDishUseCase;
import be.kdg.backend.restaurant.ports.out.dish.LoadDishPort;
import be.kdg.backend.restaurant.ports.out.dish.UpdateDishPort;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.UUID;

@Slf4j
@Service
public class PublishDishUseCaseImpl implements PublishDishUseCase {


    private final UpdateDishPort updateDishPort;
    private final LoadDishPort loadDishPort;
    private final ApplicationEventPublisher eventPublisher;


    public PublishDishUseCaseImpl(UpdateDishPort updateDishPort, LoadDishPort loadDishPort, RestaurantJpaRepository restaurantRepository, ApplicationEventPublisher eventPublisher) {
        this.updateDishPort = updateDishPort;
        this.loadDishPort = loadDishPort;
        this.eventPublisher = eventPublisher;
    }

    // publish a dish to make it visible on the restaurant's menu
    @Override
    public Dish publishDish(PublishDishCommand publishDishCommand) {


        Dish dish = loadDishPort.loadById(publishDishCommand
                .dishId()).orElseThrow(() -> new IllegalArgumentException("Dish not found"));

        if (dish.getRestaurantId().equals(publishDishCommand.restaurantId())) {
            // Check if the dish is already published
            if (dish.getDishVisibility() != be.kdg.backend.restaurant.domain.dish.DishVisibility.PUBLISHED) {
                // check if we've reached the limit
                long publishedCount = loadDishPort.countPublishedDishesByRestaurant(publishDishCommand.restaurantId());
                if (publishedCount >= 10) {
                    throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                        "Cannot publish dish: Maximum of 10 published dishes reached for this restaurant");
                }
            }

            dish.publish();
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
            eventPublisher.publishEvent(new DishPublishedEvent(
                    publishDishCommand.restaurantId().uuid(),
                    publishDishCommand.dishId().uuid()
            ));
            log.info("Published DishPublishedEvent for restaurant {} and dish {}",
                    publishDishCommand.restaurantId().uuid(), publishDishCommand.dishId().uuid());
        }else {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Dish does not belong to this restaurant");
        }

        return dish;
    }
}
