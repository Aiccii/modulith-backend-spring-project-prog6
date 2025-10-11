package be.kdg.backend.restaurant.adapters.in;

import be.kdg.backend.restaurant.adapters.in.request.CreateRestaurantRequest;
import be.kdg.backend.restaurant.adapters.in.response.RestaurantDto;
import be.kdg.backend.restaurant.domain.owner.OwnerId;
import be.kdg.backend.restaurant.domain.restaurant.Restaurant;
import be.kdg.backend.restaurant.domain.restaurant.RestaurantId;
import be.kdg.backend.restaurant.ports.in.dish.ApplyAllPendingChangesCommand;
import be.kdg.backend.restaurant.ports.in.dish.ApplyAllPendingChangesUseCase;
import be.kdg.backend.restaurant.ports.in.restaurant.CreateRestaurantCommand;
import be.kdg.backend.restaurant.ports.in.restaurant.CreateRestaurantUseCase;
import be.kdg.backend.restaurant.ports.in.restaurant.FindAllRestaurantsUseCase;
import be.kdg.backend.restaurant.ports.out.restaurant.LoadRestaurantsPort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
public class RestaurantController {


    private final FindAllRestaurantsUseCase findAllRestaurantsUseCase;
    private final CreateRestaurantUseCase createRestaurantUseCase;
    private final LoadRestaurantsPort loadRestaurantsPort;
    private final ApplyAllPendingChangesUseCase applyAllPendingChangesUseCase;


    public RestaurantController(FindAllRestaurantsUseCase findAllRestaurantsUseCase, CreateRestaurantUseCase createRestaurantUseCase, LoadRestaurantsPort loadRestaurantsPort, ApplyAllPendingChangesUseCase applyAllPendingChangesUseCase) {
        this.findAllRestaurantsUseCase = findAllRestaurantsUseCase;
        this.createRestaurantUseCase = createRestaurantUseCase;
        this.loadRestaurantsPort = loadRestaurantsPort;
        this.applyAllPendingChangesUseCase = applyAllPendingChangesUseCase;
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


    @PostMapping("/create-restaurant")
    public ResponseEntity<RestaurantDto> createRestaurant(@RequestBody CreateRestaurantRequest restaurantDto) {

        CreateRestaurantCommand command = new CreateRestaurantCommand(
                restaurantDto.ownerId()
                ,new Restaurant(
                restaurantDto.name(),
                restaurantDto.address(),
                restaurantDto.email(),
                restaurantDto.imageUrl(),
                restaurantDto.cuisineType(),
                restaurantDto.preparationTimeInMinutes(),
                restaurantDto.openingHours()
        ));

        Restaurant createdRestaurant = createRestaurantUseCase.createRestaurant(command);

        RestaurantDto response = RestaurantDto.fromDomain(createdRestaurant);
        return ResponseEntity.ok(response);
    }


    @PostMapping("/apply-pending-changes")
    public ResponseEntity<Void> applyAllPendingChanges(@RequestParam UUID restaurantId) {
        ApplyAllPendingChangesCommand command = new ApplyAllPendingChangesCommand(RestaurantId.of(restaurantId));
        try {
            applyAllPendingChangesUseCase.applyAllPendingChanges(command);
            return ResponseEntity.ok().build();
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(null);
        }
    }







}
