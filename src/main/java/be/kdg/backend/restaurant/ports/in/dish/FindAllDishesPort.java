package be.kdg.backend.restaurant.ports.in.dish;

import be.kdg.backend.restaurant.domain.dish.Dish;

import java.util.List;

public interface FindAllDishesPort {
    List<Dish> findAllDishes();
}
