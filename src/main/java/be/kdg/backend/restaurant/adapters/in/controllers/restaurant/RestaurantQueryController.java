package be.kdg.backend.restaurant.adapters.in.controllers.restaurant;

import be.kdg.backend.restaurant.domain.projection.OrderBusynessProjection;
import be.kdg.backend.restaurant.adapters.in.response.DishDto;
import be.kdg.backend.restaurant.adapters.in.response.RestaurantDetailsDto;
import be.kdg.backend.restaurant.adapters.in.response.RestaurantDto;
import be.kdg.backend.restaurant.domain.restaurant.Restaurant;
import be.kdg.backend.restaurant.domain.restaurant.RestaurantId;
import be.kdg.backend.restaurant.ports.in.restaurant.FindAllRestaurantsUseCase;
import be.kdg.backend.restaurant.ports.out.dish.LoadDishPort;
import be.kdg.backend.restaurant.ports.out.restaurant.LoadOrderBusynessProjectionPort;
import be.kdg.backend.restaurant.ports.out.restaurant.LoadRestaurantsPort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
public class RestaurantQueryController {

    private static final int DEFAULT_DELIVERY_TIME_MINUTES = 15;

    private final LoadRestaurantsPort loadRestaurantsPort;
    private final FindAllRestaurantsUseCase findAllRestaurantsUseCase;
    private final LoadOrderBusynessProjectionPort loadOrderBusynessProjectionPort;
    private final LoadDishPort loadDishPort;


    public RestaurantQueryController(LoadRestaurantsPort loadRestaurantsPort,
                                     FindAllRestaurantsUseCase findAllRestaurantsUseCase,
                                     LoadOrderBusynessProjectionPort loadOrderBusynessProjectionPort,
                                     LoadDishPort loadDishPort) {
        this.loadRestaurantsPort = loadRestaurantsPort;
        this.findAllRestaurantsUseCase = findAllRestaurantsUseCase;
        this.loadOrderBusynessProjectionPort = loadOrderBusynessProjectionPort;
        this.loadDishPort = loadDishPort;
    }

    @GetMapping("/restaurants")
    public ResponseEntity<List<RestaurantDto>> findAllRestaurants() {
        List<RestaurantDto> restaurantDtos = this.findAllRestaurantsUseCase.findAll().stream()
                .map(restaurant -> {
                    int deliveryTime = calculateGuesstimatedDeliveryTime(restaurant);
                    return RestaurantDto.fromDomainWithDeliveryTime(restaurant, deliveryTime);
                })
                .toList();

        return ResponseEntity.ok(restaurantDtos);
    }

    @GetMapping("/restaurants/{restaurantId}")
    public ResponseEntity<RestaurantDetailsDto> getRestaurantById(@PathVariable UUID restaurantId) {
        Restaurant restaurant = loadRestaurantsPort.findById(RestaurantId.of(restaurantId))
                .orElseThrow(() -> new IllegalArgumentException("Restaurant not found"));

        int deliveryTime = calculateGuesstimatedDeliveryTime(restaurant);
        RestaurantDto restaurantDto = RestaurantDto.fromDomainWithDeliveryTime(restaurant, deliveryTime);

        List<DishDto> dishes = loadDishPort.loadAllByRestaurant(RestaurantId.of(restaurantId))
                .stream()
                // Only return dishes that are PUBLISHED (customer-facing endpoint)
                .filter(dish -> dish.getDishVisibility() == be.kdg.backend.restaurant.domain.dish.DishVisibility.PUBLISHED)
                .map(DishDto::fromDomain)
                .toList();

        return ResponseEntity.ok(new RestaurantDetailsDto(restaurantDto, dishes));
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

    /**
     * Calculates guesstimated delivery time based on:
     * (delivery_time + default_prep_time) * busyness_factor
     */
    private int calculateGuesstimatedDeliveryTime(Restaurant restaurant) {
        // Base time = delivery time + preparation time
        int baseTime = DEFAULT_DELIVERY_TIME_MINUTES +
                (restaurant.getPreparationTimeInMinutes() != null ? restaurant.getPreparationTimeInMinutes() : 0);

        // Get busyness factor from projection
        double busynessFactor = loadOrderBusynessProjectionPort
                .loadByRestaurantId(restaurant.getId().uuid())
                .map(OrderBusynessProjection::getBusynessFactor)
                .orElse(1.0);

        // Calculate final time
        return (int) Math.ceil(baseTime * busynessFactor);
    }
}
