package be.kdg.backend.restaurant.ports.out.dish;


import be.kdg.backend.restaurant.domain.dish.Dish;
import be.kdg.backend.restaurant.domain.dish.DishId;
import be.kdg.backend.restaurant.domain.restaurant.RestaurantId;

import java.util.List;
import java.util.Optional;

public interface LoadDishPort {

    Optional<Dish> loadById(DishId id);

    List<Dish> loadAll();

    List<Dish> loadAllByRestaurant(RestaurantId restaurantId);

    long countPublishedDishesByRestaurant(RestaurantId restaurantId);
}
