package be.kdg.backend.restaurant.core.restaurant;

import be.kdg.backend.restaurant.domain.restaurant.Restaurant;
import be.kdg.backend.restaurant.ports.in.restaurant.FindAllRestaurantsUseCase;
import be.kdg.backend.restaurant.ports.out.restaurant.LoadRestaurantsPort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FindAllRestaurantsUseCaseImpl implements FindAllRestaurantsUseCase {


    private final LoadRestaurantsPort loadRestaurantsPort;

    public FindAllRestaurantsUseCaseImpl(LoadRestaurantsPort loadRestaurantsPort) {
        this.loadRestaurantsPort = loadRestaurantsPort;
    }

    /**
     * @return
     */
    @Override
    public List<Restaurant> findAll() {
        return this.loadRestaurantsPort.findAll();
    }
}
