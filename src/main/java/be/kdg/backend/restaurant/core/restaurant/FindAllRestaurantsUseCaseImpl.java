package be.kdg.backend.restaurant.core.restaurant;

import be.kdg.backend.restaurant.domain.restaurant.Restaurant;
import be.kdg.backend.restaurant.ports.in.restaurant.FindAllRestaurantsUseCase;
import be.kdg.backend.restaurant.ports.out.restaurant.LoadRestaurants;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FindAllRestaurantsUseCaseImpl implements FindAllRestaurantsUseCase {


    private final LoadRestaurants loadRestaurants;

    public FindAllRestaurantsUseCaseImpl(LoadRestaurants loadRestaurants) {
        this.loadRestaurants = loadRestaurants;
    }

    /**
     * @return
     */
    @Override
    public List<Restaurant> findAll() {
        return this.loadRestaurants.findAll();
    }
}
