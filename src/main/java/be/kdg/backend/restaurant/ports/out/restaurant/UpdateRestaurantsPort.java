package be.kdg.backend.restaurant.ports.out.restaurant;

import be.kdg.backend.restaurant.domain.restaurant.Restaurant;

import java.util.UUID;

public interface UpdateRestaurantsPort {

    Restaurant update(Restaurant restaurant);
    Restaurant save(Restaurant restaurant);
    void deleteById(UUID id);

}
