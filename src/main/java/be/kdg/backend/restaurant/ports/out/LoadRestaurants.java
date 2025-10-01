package be.kdg.backend.restaurant.ports.out;

import be.kdg.backend.restaurant.domain.Restaurant;
import be.kdg.backend.restaurant.domain.RestaurantId;

import java.util.List;
import java.util.Optional;

public interface LoadRestaurants {

    Optional<Restaurant> loadById(RestaurantId id);

    List<Restaurant> loadAll();

}
