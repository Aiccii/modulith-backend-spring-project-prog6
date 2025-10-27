package be.kdg.backend.restaurant.core.dish;

import be.kdg.backend.common.events.DishPublishedEvent;
import be.kdg.backend.restaurant.adapters.out.dish.DishJpaEntity;
import be.kdg.backend.restaurant.adapters.out.dish.DishJpaRepository;
import be.kdg.backend.restaurant.adapters.out.restaurant.RestaurantJpaRepository;
import be.kdg.backend.restaurant.domain.dish.*;
import be.kdg.backend.restaurant.domain.restaurant.RestaurantId;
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


//    private final DishJpaRepository dishRepository;
    private final UpdateDishPort updateDishPort; // TODO
    private final LoadDishPort loadDishPort;
    private final RestaurantJpaRepository restaurantRepository;
    private final ApplicationEventPublisher eventPublisher;


    public PublishDishUseCaseImpl(UpdateDishPort updateDishPort, LoadDishPort loadDishPort, RestaurantJpaRepository restaurantRepository, ApplicationEventPublisher eventPublisher) {
        this.updateDishPort = updateDishPort;
        this.loadDishPort = loadDishPort;
        this.restaurantRepository = restaurantRepository;
        this.eventPublisher = eventPublisher;
    }

    /**
     * @param publishDishCommand
     * @return
     */
    @Override
    public Dish publishDish(PublishDishCommand publishDishCommand) {


        Dish dish = loadDishPort.loadById(publishDishCommand
                .dishId()).orElseThrow(() -> new IllegalArgumentException("Dish not found"));

        if (dish.getRestaurantId().equals(publishDishCommand.restaurantId())) {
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
