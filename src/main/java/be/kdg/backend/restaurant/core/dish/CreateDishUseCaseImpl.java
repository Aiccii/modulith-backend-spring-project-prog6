package be.kdg.backend.restaurant.core.dish;

import be.kdg.backend.restaurant.domain.dish.Dish;
import be.kdg.backend.restaurant.ports.in.dish.CreateDishUseCase;
import be.kdg.backend.restaurant.ports.in.dish.CreateDishCommand;
import be.kdg.backend.restaurant.ports.out.dish.CreateDishPort;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class CreateDishUseCaseImpl implements CreateDishUseCase {

    private final CreateDishPort createDishPort;

    public CreateDishUseCaseImpl(CreateDishPort createDishPort) {
        this.createDishPort = createDishPort;
    }


    /**
     * @param command
     * @return
     */
    @Override
    public Dish createDish(CreateDishCommand command) {
        log.info("Create dish command: {}", command);

        Dish dish = new Dish(
                command.dish().getName(),
                command.dish().getDishType(),
                command.dish().getFoodTags(),
                command.dish().getDescription(),
                command.dish().getPrice(),
                command.dish().getImageUrl(),
                command.dish().getDishVisibility()
        );

        return this.createDishPort.create(dish);
    }
}

