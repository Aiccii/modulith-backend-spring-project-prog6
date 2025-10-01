package be.kdg.backend.restaurant.ports.out;

import be.kdg.backend.restaurant.domain.dish.Dish;

public interface UpdateDishPort {

    Dish update(Dish dish);

}
