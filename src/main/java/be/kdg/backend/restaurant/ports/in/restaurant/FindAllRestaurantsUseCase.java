package be.kdg.backend.restaurant.ports.in.restaurant;

import be.kdg.backend.restaurant.domain.restaurant.Restaurant;

import java.util.List;

public interface FindAllRestaurantsUseCase {

    List<Restaurant> findAll();

}
