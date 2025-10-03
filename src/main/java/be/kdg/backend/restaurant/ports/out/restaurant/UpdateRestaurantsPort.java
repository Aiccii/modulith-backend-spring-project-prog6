package be.kdg.backend.restaurant.ports.out.restaurant;

import be.kdg.backend.restaurant.domain.restaurant.Restaurant;

public interface UpdateRestaurantsPort {

    Restaurant update(Restaurant restaurant);

}
