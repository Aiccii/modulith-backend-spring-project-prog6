package be.kdg.backend.restaurant.ports.out.dishDraft;


import be.kdg.backend.restaurant.domain.dish.Dish;
import be.kdg.backend.restaurant.domain.dish.DishId;
import be.kdg.backend.restaurant.domain.dish.DraftDish;
import be.kdg.backend.restaurant.domain.dish.DraftDishId;
import be.kdg.backend.restaurant.domain.restaurant.RestaurantId;

import java.util.List;
import java.util.Optional;

public interface LoadDraftDishPort {

    Optional<DraftDish> loadById(DraftDishId id);

    List<DraftDish> loadAll();

    List<DraftDish> loadAllByRestaurant(RestaurantId restaurantId);
}
