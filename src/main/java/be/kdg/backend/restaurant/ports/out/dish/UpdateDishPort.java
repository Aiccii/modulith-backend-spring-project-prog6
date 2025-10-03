package be.kdg.backend.restaurant.ports.out.dish;

import be.kdg.backend.restaurant.domain.dish.Dish;

public interface UpdateDishPort {

    Dish update(Dish dish);

}
