package be.kdg.backend.restaurant.ports.out.restaurant;

import be.kdg.backend.restaurant.domain.restaurant.Restaurant;
import be.kdg.backend.restaurant.domain.restaurant.RestaurantId;

import java.util.List;
import java.util.Optional;

public interface LoadRestaurantsPort {

    Optional<Restaurant> findById(RestaurantId id);
    List<Restaurant> findAll();

}
