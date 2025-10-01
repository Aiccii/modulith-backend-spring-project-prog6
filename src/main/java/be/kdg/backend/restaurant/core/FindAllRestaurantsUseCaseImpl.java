package be.kdg.backend.restaurant.core;

import be.kdg.backend.restaurant.domain.Restaurant;
import be.kdg.backend.restaurant.ports.in.FindAllRestaurantsUseCase;

import java.util.List;

public class FindAllRestaurantsUseCaseImpl implements FindAllRestaurantsUseCase {
    /**
     * @return
     */
    @Override
    public List<Restaurant> findAll() {
        return List.of();
    }
}
