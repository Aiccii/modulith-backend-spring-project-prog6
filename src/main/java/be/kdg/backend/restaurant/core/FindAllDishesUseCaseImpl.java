package be.kdg.backend.restaurant.core;

import be.kdg.backend.restaurant.domain.dish.Dish;
import be.kdg.backend.restaurant.ports.in.FindAllDishesPort;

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
