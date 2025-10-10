package be.kdg.backend.restaurant.core.dish;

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
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Slf4j
@Service
public class UnPublishDishUseCaseImpl implements UnPublishDishUseCase {


    private final DishJpaRepository dishRepository;
    private final RestaurantJpaRepository restaurantRepository;


    public UnPublishDishUseCaseImpl(DishJpaRepository dishRepository, RestaurantJpaRepository restaurantRepository) {
        this.dishRepository = dishRepository;
        this.restaurantRepository = restaurantRepository;
    }


    /**
     * @param unPublishDishCommand
     * @return
     */
    @Override
    public Dish unPublishDish(UnPublishDishCommand unPublishDishCommand) {
        Dish dish = dishRepository.findById(
                unPublishDishCommand.dishId().uuid()).map(
                dishJpaEntity -> new Dish(DishId.of(dishJpaEntity.getId()),
                        dishJpaEntity.getName(),
                        dishJpaEntity.getDishType(),
                        dishJpaEntity.getFoodTags(),
                        dishJpaEntity.getDescription(),
                        dishJpaEntity.getPrice(),
                        dishJpaEntity.getImageUrl(),
                        dishJpaEntity.getDishVisibility(),
                        RestaurantId.of(dishJpaEntity.getRestaurantId()))
        ).orElseThrow(() -> new IllegalArgumentException("Dish not found"));

        if (dish.getRestaurantId().equals(unPublishDishCommand.restaurantId())) {
            dish.unpublish();
            dishRepository.save(new DishJpaEntity(
                    dish.getDishId().uuid(),
                    dish.getName(),
                    dish.getDishType(),
                    dish.getFoodTags(),
                    dish.getDescription(),
                    dish.getPrice(),
                    dish.getImageUrl(),
                    dish.getDishVisibility(),
                    dish.getRestaurantId().uuid()
            ));
        }else {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Dish does not belong to this restaurant");
        }

        return dish;
    }
}
