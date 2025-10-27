package be.kdg.backend.restaurant.adapters.in.controllers.restaurant;

import be.kdg.backend.restaurant.adapters.in.response.RestaurantDto;
import be.kdg.backend.restaurant.domain.restaurant.Restaurant;
import be.kdg.backend.restaurant.domain.restaurant.RestaurantId;
import be.kdg.backend.restaurant.ports.in.restaurant.FindAllRestaurantsUseCase;
import be.kdg.backend.restaurant.ports.out.restaurant.LoadRestaurantsPort;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
public class RestaurantQueryController {

    private final LoadRestaurantsPort loadRestaurantsPort;
    private final FindAllRestaurantsUseCase findAllRestaurantsUseCase;


    public RestaurantQueryController(LoadRestaurantsPort loadRestaurantsPort, FindAllRestaurantsUseCase findAllRestaurantsUseCase) {
        this.loadRestaurantsPort = loadRestaurantsPort;
        this.findAllRestaurantsUseCase = findAllRestaurantsUseCase;
    }

    @GetMapping("/restaurants")
    @PreAuthorize("permitAll()")
    public ResponseEntity<List<RestaurantDto>> findAllRestaurants() {
        List<RestaurantDto> restaurantDtos = this.findAllRestaurantsUseCase.findAll().stream()
                .map(RestaurantDto::fromDomain).toList();

        return ResponseEntity.ok(restaurantDtos);
    }

    @GetMapping("/restaurants/{restaurantId}/status")
    @PreAuthorize("permitAll()")
    public ResponseEntity<Map<String, Object>> getRestaurantStatus(@PathVariable UUID restaurantId) {
        Restaurant restaurant = loadRestaurantsPort.findById(RestaurantId.of(restaurantId))
                .orElseThrow(() -> new IllegalArgumentException("Restaurant not found"));

        return ResponseEntity.ok(Map.of(
                "restaurantId", restaurant.getId().uuid(),
                "name", restaurant.getName(),
                "isOpen", restaurant.isOpen(),
                "manuallyOpen", restaurant.isManuallyOpen(),
                "manualOverrideActive", restaurant.isManualOverrideActive()
        ));
    }
}
