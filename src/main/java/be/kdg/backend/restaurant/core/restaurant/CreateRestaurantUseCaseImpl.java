package be.kdg.backend.restaurant.core.restaurant;

import be.kdg.backend.restaurant.domain.restaurant.Restaurant;
import be.kdg.backend.restaurant.domain.restaurant.RestaurantId;
import be.kdg.backend.restaurant.ports.in.restaurant.CreateRestaurantCommand;
import be.kdg.backend.restaurant.ports.in.restaurant.CreateRestaurantUseCase;
import be.kdg.backend.restaurant.ports.out.restaurant.CreateRestaurantPort;
import be.kdg.backend.restaurant.ports.out.restaurant.LoadRestaurantsPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CreateRestaurantUseCaseImpl implements CreateRestaurantUseCase {

    private final Logger log = LoggerFactory.getLogger(CreateRestaurantUseCaseImpl.class);


    private final CreateRestaurantPort createRestaurantPort;
    private final LoadRestaurantsPort loadRestaurantsPort;

    public CreateRestaurantUseCaseImpl(CreateRestaurantPort createRestaurantPort, LoadRestaurantsPort loadRestaurantsPort) {
        this.createRestaurantPort = createRestaurantPort;
        this.loadRestaurantsPort = loadRestaurantsPort;
    }

    /**
     * @param command
     * @return
     */
    @Override
    @Transactional
    public Restaurant createRestaurant(CreateRestaurantCommand command) {
        log.info("Creating restaurant {}", command);

//        var existingResto = loadRestaurantsPort.findById(command.restaurant().getId());
//        if (existingResto.isPresent()) {
//            throw new RuntimeException("Restaurant with id " + command.restaurant().getId() + " already exists");
//        }

        Restaurant restaurant = new Restaurant(
                RestaurantId.create(),
                command.restaurant().getName(),
                command.restaurant().getAddress(),
                command.restaurant().getEmail(),
                command.restaurant().getImageUrl(),
                command.restaurant().getCuisineType(),
                command.restaurant().getPreparationTimeInMinutes(),
                command.restaurant().getOpeningHours()
        );

        return this.createRestaurantPort.create(restaurant);
    }





}
