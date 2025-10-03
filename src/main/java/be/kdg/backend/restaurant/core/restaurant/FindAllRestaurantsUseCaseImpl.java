package be.kdg.backend.restaurant.core.restaurant;

import be.kdg.backend.restaurant.domain.restaurant.Restaurant;
import be.kdg.backend.restaurant.ports.in.restaurant.FindAllRestaurantsUseCase;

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
