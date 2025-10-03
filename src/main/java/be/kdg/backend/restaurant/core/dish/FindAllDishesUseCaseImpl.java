package be.kdg.backend.restaurant.core.dish;

import be.kdg.backend.restaurant.domain.dish.Dish;
import be.kdg.backend.restaurant.ports.in.dish.FindAllDishesPort;

import java.util.List;

public class FindAllDishesUseCaseImpl implements FindAllDishesPort {
    /**
     * @return
     */
    @Override
    public List<Dish> findAllDishes() {
        return List.of();
    }
}
