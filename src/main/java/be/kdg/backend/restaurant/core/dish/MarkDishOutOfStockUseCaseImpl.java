package be.kdg.backend.restaurant.core.dish;

import be.kdg.backend.restaurant.adapters.out.dish.DishJpaEntity;
import be.kdg.backend.restaurant.adapters.out.dish.DishJpaRepository;
import be.kdg.backend.restaurant.domain.dish.Dish;
import be.kdg.backend.restaurant.domain.dish.DishId;
import be.kdg.backend.restaurant.domain.restaurant.RestaurantId;
import be.kdg.backend.restaurant.ports.in.dish.MarkDishOutOfStockCommand;
import be.kdg.backend.restaurant.ports.in.dish.MarkDishOutOfStockUseCase;
import be.kdg.backend.restaurant.ports.out.dish.LoadDishPort;
import be.kdg.backend.restaurant.ports.out.dish.UpdateDishPort;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Slf4j
@Service
public class MarkDishOutOfStockUseCaseImpl implements MarkDishOutOfStockUseCase {

    private final UpdateDishPort updateDishPort;
    private final LoadDishPort loadDishPort;

    public MarkDishOutOfStockUseCaseImpl(UpdateDishPort updateDishPort, LoadDishPort loadDishPort) {
        this.updateDishPort = updateDishPort;
        this.loadDishPort = loadDishPort;
    }

    /**
     * @param command
     * @return
     */
    @Override
    public Dish MarkDishOutOfStock(MarkDishOutOfStockCommand command) {
        Dish dish = loadDishPort.loadById(command.dishId()).orElseThrow(() -> new IllegalArgumentException("Dish not found"));

        if (dish.getRestaurantId().equals(command.restaurantId())) {
            dish.markOutOfStock();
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
        }else {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Dish does not belong to this restaurant");
        }

        return dish;
    }
}
