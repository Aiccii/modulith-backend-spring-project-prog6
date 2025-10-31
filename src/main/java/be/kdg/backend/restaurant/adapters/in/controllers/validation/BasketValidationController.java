package be.kdg.backend.restaurant.adapters.in.controllers.validation;

import be.kdg.backend.restaurant.domain.dish.Dish;
import be.kdg.backend.restaurant.domain.dish.DishId;
import be.kdg.backend.restaurant.domain.dish.DishVisibility;
import be.kdg.backend.restaurant.domain.restaurant.Restaurant;
import be.kdg.backend.restaurant.domain.restaurant.RestaurantId;
import be.kdg.backend.restaurant.ports.out.dish.LoadDishPort;
import be.kdg.backend.restaurant.ports.out.restaurant.LoadRestaurantsPort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.*;
import java.util.stream.Collectors;

@RestController
public class BasketValidationController {

    private final LoadRestaurantsPort loadRestaurantsPort;
    private final LoadDishPort loadDishPort;

    public BasketValidationController(LoadRestaurantsPort loadRestaurantsPort,
                                      LoadDishPort loadDishPort) {
        this.loadRestaurantsPort = loadRestaurantsPort;
        this.loadDishPort = loadDishPort;
    }

    @PostMapping("/basket/validate")
    public ResponseEntity<BasketValidationResponse> validateBasket(@RequestBody BasketValidationRequest request) {
        List<String> errors = new ArrayList<>();

        // Check if basket is empty
        if (request.items() == null || request.items().isEmpty()) {
            errors.add("Basket is empty");
            return ResponseEntity.ok(new BasketValidationResponse(false, errors));
        }

        // Check if all items are from the same restaurant
        Set<UUID> restaurantIds = request.items().stream()
                .map(BasketItem::restaurantId)
                .collect(Collectors.toSet());

        if (restaurantIds.size() > 1) {
            errors.add("Basket contains items from multiple restaurants");
            return ResponseEntity.ok(new BasketValidationResponse(false, errors));
        }

        UUID restaurantId = restaurantIds.iterator().next();

        // Check if restaurant exists and is open
        Optional<Restaurant> restaurantOpt = loadRestaurantsPort.findById(RestaurantId.of(restaurantId));
        if (restaurantOpt.isEmpty()) {
            errors.add("Restaurant not found");
            return ResponseEntity.ok(new BasketValidationResponse(false, errors));
        }

        Restaurant restaurant = restaurantOpt.get();
        if (!restaurant.isOpen()) {
            errors.add("Restaurant is currently closed");
        }

        // Validate each dish
        for (BasketItem item : request.items()) {
            Optional<Dish> dishOpt = loadDishPort.loadById(DishId.of(item.dishId()));

            if (dishOpt.isEmpty()) {
                errors.add("Dish not found: " + item.dishId());
                continue;
            }

            Dish dish = dishOpt.get();

            // Check if dish belongs to the restaurant
            if (!dish.getRestaurantId().equals(restaurantId)) {
                errors.add("Dish " + item.dishId() + " does not belong to restaurant " + restaurantId);
            }

            // Check if dish is available
            if (dish.getDishVisibility() != DishVisibility.PUBLISHED) {
                errors.add("Dish " + dish.getName() + " is not available (status: " + dish.getDishVisibility() + ")");
            }

            // Check quantity
            if (item.quantity() <= 0) {
                errors.add("Invalid quantity for dish " + dish.getName());
            }
        }

        boolean isValid = errors.isEmpty();
        return ResponseEntity.ok(new BasketValidationResponse(isValid, errors));
    }

    public record BasketValidationRequest(List<BasketItem> items) {}

    public record BasketItem(UUID restaurantId, UUID dishId, int quantity) {}

    public record BasketValidationResponse(boolean valid, List<String> errors) {}
}
