package be.kdg.backend.restaurant.core.dish;

import be.kdg.backend.restaurant.domain.dish.Dish;
import be.kdg.backend.restaurant.domain.dish.DishVisibility;
import be.kdg.backend.restaurant.domain.owner.Owner;
import be.kdg.backend.restaurant.domain.restaurant.Restaurant;
import be.kdg.backend.restaurant.ports.in.dish.CreateDishUseCase;
import be.kdg.backend.restaurant.ports.in.dish.CreateDishCommand;
import be.kdg.backend.restaurant.ports.out.dish.CreateDishPort;
import be.kdg.backend.restaurant.ports.out.dish.LoadDishPort;
import be.kdg.backend.restaurant.ports.out.restaurant.LoadRestaurantsPort;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Slf4j
@Service
public class CreateDishUseCaseImpl implements CreateDishUseCase {

    private final CreateDishPort createDishPort;
    private final LoadRestaurantsPort loadRestaurantsPort;
    private final LoadDishPort loadDishPort;

    public CreateDishUseCaseImpl(CreateDishPort createDishPort, LoadRestaurantsPort loadRestaurantsPort, LoadDishPort loadDishPort) {
        this.createDishPort = createDishPort;
        this.loadRestaurantsPort = loadRestaurantsPort;
        this.loadDishPort = loadDishPort;
    }


    /**
     * @param command
     * @return
     */
    @Override
    public Dish createDish(CreateDishCommand command) {
        log.info("Create dish command: {}", command);

        // Check if creating a PUBLISHED dish
        if (command.dish().getDishVisibility() == DishVisibility.PUBLISHED) {
            long publishedCount = loadDishPort.countPublishedDishesByRestaurant(command.restaurantId());
            if (publishedCount >= 10) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Cannot create dish: Maximum of 10 published dishes reached for this restaurant");
            }
        }

        Dish dish = new Dish(
                command.dish().getName(),
                command.dish().getDishType(),
                command.dish().getFoodTags(),
                command.dish().getDescription(),
                command.dish().getPrice(),
                command.dish().getImageUrl(),
                command.dish().getDishVisibility(),
                command.restaurantId()
        );


        return this.createDishPort.create(dish);
    }
}

