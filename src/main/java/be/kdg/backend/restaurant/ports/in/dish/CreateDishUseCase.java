package be.kdg.backend.restaurant.ports.in.dish;

import be.kdg.backend.restaurant.domain.dish.Dish;

public interface CreateDishUseCase {
    Dish createDish(CreateDishCommand command);
}
