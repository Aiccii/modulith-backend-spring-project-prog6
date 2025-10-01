package be.kdg.backend.restaurant.ports.out;

import be.kdg.backend.restaurant.domain.Restaurant;

public interface UpdateRestaurantsPort {

    Restaurant update(Restaurant restaurant);

}
