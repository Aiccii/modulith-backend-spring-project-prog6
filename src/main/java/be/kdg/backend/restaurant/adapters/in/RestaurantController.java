package be.kdg.backend.restaurant.adapters.in;

import be.kdg.backend.restaurant.adapters.in.response.RestaurantDto;
import be.kdg.backend.restaurant.domain.restaurant.Restaurant;
import be.kdg.backend.restaurant.ports.in.restaurant.CreateRestaurantUseCase;
import be.kdg.backend.restaurant.ports.in.restaurant.FindAllRestaurantsUseCase;
import be.kdg.backend.restaurant.ports.out.restaurant.LoadRestaurants;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class RestaurantController {


    private final FindAllRestaurantsUseCase findAllRestaurantsUseCase;
    private final CreateRestaurantUseCase createRestaurantUseCase;
    private final LoadRestaurants loadRestaurants;


    public RestaurantController(FindAllRestaurantsUseCase findAllRestaurantsUseCase, CreateRestaurantUseCase createRestaurantUseCase, LoadRestaurants loadRestaurants) {
        this.findAllRestaurantsUseCase = findAllRestaurantsUseCase;
        this.createRestaurantUseCase = createRestaurantUseCase;
        this.loadRestaurants = loadRestaurants;
    }


    @GetMapping("/restaurants")
    public ResponseEntity<List<RestaurantDto>> findAllRestaurants() {
        List<RestaurantDto> restaurantDtos = this.findAllRestaurantsUseCase.findAll().stream()
                .map(restaurant -> new RestaurantDto(
                        restaurant.getName(),
                        restaurant.getAddress(),
                        restaurant.getEmail(),
                        restaurant.getImageUrl(),
                        restaurant.getCuisineType(),
                        restaurant.getPreparationTimeInMinutes(),
                        restaurant.getOpeningHours()
                )).toList();

        return ResponseEntity.ok(restaurantDtos);
    }






}
