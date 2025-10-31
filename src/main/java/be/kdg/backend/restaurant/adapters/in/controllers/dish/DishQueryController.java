package be.kdg.backend.restaurant.adapters.in.controllers.dish;

import be.kdg.backend.restaurant.adapters.in.response.DishDto;
import be.kdg.backend.restaurant.domain.dish.Dish;
import be.kdg.backend.restaurant.domain.dish.DishId;
import be.kdg.backend.restaurant.domain.dish.DishVisibility;
import be.kdg.backend.restaurant.domain.owner.Owner;
import be.kdg.backend.restaurant.domain.owner.OwnerId;
import be.kdg.backend.restaurant.domain.restaurant.RestaurantId;
import be.kdg.backend.restaurant.ports.out.dish.LoadDishPort;
import be.kdg.backend.restaurant.ports.out.owner.LoadOwnerPort;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

@RestController
public class DishQueryController {

    private final LoadDishPort loadDishPort;
    private final LoadOwnerPort loadOwnerPort;

    public DishQueryController(LoadDishPort loadDishPort, LoadOwnerPort loadOwnerPort) {
        this.loadDishPort = loadDishPort;
        this.loadOwnerPort = loadOwnerPort;
    }


    // helper method
    private RestaurantId getRestaurantIdForOwner(UUID ownerId) {
        Owner owner = loadOwnerPort.loadById(OwnerId.of(ownerId))
                .orElseThrow(() -> {
                    System.err.println("Owner not found in database: " + ownerId);
                    System.err.println("Did you run /create-owner endpoint first?");
                    return new IllegalStateException("Owner not found. Please create owner first.");
                });

        if (owner.getRestaurantId() == null) {
            System.err.println("Owner " + ownerId + " exists but has no restaurant assigned");
            System.err.println("Did you run /create-restaurant endpoint first?");
            throw new IllegalStateException("Owner has no restaurant. Please create restaurant first.");
        }

        System.out.println("Retrieved restaurant " + owner.getRestaurantId().uuid() + " for owner " + ownerId);
        return owner.getRestaurantId();
    }


    @GetMapping("/dishes/{dish-id}")
    public ResponseEntity<Dish> getDish(@PathVariable("dish-id") UUID dishId) {
        Optional<Dish> dish = loadDishPort.loadById(DishId.of(dishId));
        // Only return dishes that are PUBLISHED (customer-facing endpoint)
        return dish
                .filter(d -> d.getDishVisibility() == DishVisibility.PUBLISHED)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }


    @GetMapping("/all-published-dishes")
    public ResponseEntity<List<Dish>> getAllPublishedDishes() {
        List<Dish> allDishes = loadDishPort.loadAll();
        if (allDishes == null) {
            return ResponseEntity.ok(List.of());
        }
        // Only return dishes that are PUBLISHED (customer-facing endpoint)
        List<Dish> publishedDishes = allDishes.stream()
                .filter(dish -> dish.getDishVisibility() == DishVisibility.PUBLISHED)
                .toList();
        return ResponseEntity.ok(publishedDishes);
    }

    @GetMapping("/all-restaurant-dishes")
    public ResponseEntity<List<Dish>> getAllDishes(@AuthenticationPrincipal Jwt jwt) {
        // Extract owner ID from JWT token
        String ownerIdFromToken = jwt.getClaimAsString("sub");
        UUID ownerId = UUID.fromString(ownerIdFromToken);

        // Get restaurant ID from owner
        RestaurantId restaurantId = getRestaurantIdForOwner(ownerId);

        // Load all dishes for this owner's restaurant
        List<Dish> allDishes = loadDishPort.loadAllByRestaurant(restaurantId);
        return ResponseEntity.ok(Objects.requireNonNullElseGet(allDishes, List::of));
    }

    @GetMapping("/restaurants/{restaurantId}/dishes")
    public ResponseEntity<List<DishDto>> getDishesByRestaurant(@PathVariable UUID restaurantId) {
        List<DishDto> dishes = loadDishPort.loadAllByRestaurant(RestaurantId.of(restaurantId))
                .stream()
                // Only return dishes that are PUBLISHED (customer-facing endpoint)
                .filter(dish -> dish.getDishVisibility() == DishVisibility.PUBLISHED)
                .map(DishDto::fromDomain)
                .toList();
        return ResponseEntity.ok(dishes);
    }

}
