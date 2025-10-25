package be.kdg.backend.restaurant.adapters.in;

import be.kdg.backend.restaurant.adapters.in.request.CreateRestaurantRequest;
import be.kdg.backend.restaurant.adapters.in.response.RestaurantDto;
import be.kdg.backend.restaurant.domain.owner.OwnerId;
import be.kdg.backend.restaurant.domain.restaurant.Restaurant;
import be.kdg.backend.restaurant.domain.restaurant.RestaurantId;
import be.kdg.backend.restaurant.ports.in.dish.ApplyAllPendingChangesCommand;
import be.kdg.backend.restaurant.ports.in.dish.ApplyAllPendingChangesUseCase;
import be.kdg.backend.restaurant.ports.in.restaurant.*;
import be.kdg.backend.restaurant.ports.out.restaurant.LoadRestaurantsPort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
public class RestaurantController {


    private final FindAllRestaurantsUseCase findAllRestaurantsUseCase;
    private final CreateRestaurantUseCase createRestaurantUseCase;
    private final LoadRestaurantsPort loadRestaurantsPort;
    private final ApplyAllPendingChangesUseCase applyAllPendingChangesUseCase;
    private final ManualRestaurantControlUseCase manualRestaurantControlUseCase;


    public RestaurantController(
            FindAllRestaurantsUseCase findAllRestaurantsUseCase,
            CreateRestaurantUseCase createRestaurantUseCase,
            LoadRestaurantsPort loadRestaurantsPort,
            ApplyAllPendingChangesUseCase applyAllPendingChangesUseCase,
            ManualRestaurantControlUseCase manualRestaurantControlUseCase) {
        this.findAllRestaurantsUseCase = findAllRestaurantsUseCase;
        this.createRestaurantUseCase = createRestaurantUseCase;
        this.loadRestaurantsPort = loadRestaurantsPort;
        this.applyAllPendingChangesUseCase = applyAllPendingChangesUseCase;
        this.manualRestaurantControlUseCase = manualRestaurantControlUseCase;
    }


    @GetMapping("/restaurants")
    public ResponseEntity<List<RestaurantDto>> findAllRestaurants() {
        List<RestaurantDto> restaurantDtos = this.findAllRestaurantsUseCase.findAll().stream()
                .map(RestaurantDto::fromDomain).toList();

        return ResponseEntity.ok(restaurantDtos);
    }


    @PostMapping("/create-restaurant")
    public ResponseEntity<RestaurantDto> createRestaurant(@RequestBody CreateRestaurantRequest restaurantDto) {

        CreateRestaurantCommand command = new CreateRestaurantCommand(
                restaurantDto.ownerId(),
                new Restaurant(
                        restaurantDto.name(),
                        restaurantDto.address(),
                        restaurantDto.email(),
                        restaurantDto.imageUrl(),
                        restaurantDto.cuisineType(),
                        restaurantDto.preparationTimeInMinutes(),
                        restaurantDto.openingHoursSchedule()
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

    @PostMapping("/restaurants/{restaurantId}/manually-open")
    public ResponseEntity<Map<String, Object>> manuallyOpenRestaurant(@PathVariable UUID restaurantId) {
        ManuallyOpenRestaurantCommand command = new ManuallyOpenRestaurantCommand(RestaurantId.of(restaurantId));
        Restaurant restaurant = manualRestaurantControlUseCase.manuallyOpen(command);

        return ResponseEntity.ok(Map.of(
                "restaurantId", restaurant.getId().uuid(),
                "name", restaurant.getName(),
                "isOpen", restaurant.isOpen(),
                "manuallyOpen", restaurant.isManuallyOpen(),
                "manualOverrideActive", restaurant.isManualOverrideActive(),
                "message", "Restaurant manually opened"
        ));
    }

    @PostMapping("/restaurants/{restaurantId}/manually-close")
    public ResponseEntity<Map<String, Object>> manuallyCloseRestaurant(@PathVariable UUID restaurantId) {
        ManuallyCloseRestaurantCommand command = new ManuallyCloseRestaurantCommand(RestaurantId.of(restaurantId));
        Restaurant restaurant = manualRestaurantControlUseCase.manuallyClose(command);

        return ResponseEntity.ok(Map.of(
                "restaurantId", restaurant.getId().uuid(),
                "name", restaurant.getName(),
                "isOpen", restaurant.isOpen(),
                "manuallyOpen", restaurant.isManuallyOpen(),
                "manualOverrideActive", restaurant.isManualOverrideActive(),
                "message", "Restaurant manually closed"
        ));
    }

    @PostMapping("/restaurants/{restaurantId}/clear-manual-override")
    public ResponseEntity<Map<String, Object>> clearManualOverride(@PathVariable UUID restaurantId) {
        ClearManualOverrideCommand command = new ClearManualOverrideCommand(RestaurantId.of(restaurantId));
        Restaurant restaurant = manualRestaurantControlUseCase.clearManualOverride(command);

        return ResponseEntity.ok(Map.of(
                "restaurantId", restaurant.getId().uuid(),
                "name", restaurant.getName(),
                "isOpen", restaurant.isOpen(),
                "manualOverrideActive", restaurant.isManualOverrideActive(),
                "message", "Manual override cleared, restaurant following scheduled hours"
        ));
    }

    @GetMapping("/restaurants/{restaurantId}/status")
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
