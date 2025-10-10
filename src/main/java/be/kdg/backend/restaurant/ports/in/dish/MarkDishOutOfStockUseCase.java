package be.kdg.backend.restaurant.ports.in.dish;

import be.kdg.backend.restaurant.domain.dish.Dish;

public interface MarkDishOutOfStockUseCase {
    Dish MarkDishOutOfStock(MarkDishOutOfStockCommand command);
}
