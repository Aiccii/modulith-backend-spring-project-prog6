package be.kdg.backend.restaurant.ports.in;

import be.kdg.backend.restaurant.domain.Restaurant;

import java.util.List;

public interface FindAllRestaurantsUseCase {

    List<Restaurant> findAll();

}
