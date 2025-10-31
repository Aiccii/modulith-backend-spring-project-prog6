package be.kdg.backend.restaurant.core.pricerange;

import be.kdg.backend.restaurant.domain.dish.Dish;
import be.kdg.backend.restaurant.domain.dish.DishVisibility;
import be.kdg.backend.restaurant.domain.restaurant.PriceRange;
import be.kdg.backend.restaurant.domain.restaurant.PriceRangeCriteria;
import be.kdg.backend.restaurant.domain.restaurant.RestaurantId;
import be.kdg.backend.restaurant.ports.out.dish.LoadDishPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;


@Service
public class PriceRangeCalculatorService {

    private static final Logger log = LoggerFactory.getLogger(PriceRangeCalculatorService.class);

    private final LoadDishPort loadDishPort;
    private final PriceRangeCriteria priceRangeCriteria;

    public PriceRangeCalculatorService(LoadDishPort loadDishPort) {
        this.loadDishPort = loadDishPort;
        this.priceRangeCriteria = PriceRangeCriteria.DEFAULT;
    }

    // calculates the price range for a restaurant based on dishes prices
    public PriceRange calculatePriceRange(RestaurantId restaurantId) {
        List<Dish> dishes = loadDishPort.loadAllByRestaurant(restaurantId);

        // Filter only PUBLISHED dishes
        List<Dish> publishedDishes = dishes.stream()
                .filter(dish -> dish.getDishVisibility() == DishVisibility.PUBLISHED)
                .toList();

        if (publishedDishes.isEmpty()) {
            log.debug("No published dishes found for restaurant {}. Defaulting to REGULAR price range.", 
                     restaurantId.uuid());
            return PriceRange.REGULAR;
        }

        BigDecimal averagePrice = calculateAveragePrice(publishedDishes);
        PriceRange priceRange = priceRangeCriteria.determinePriceRange(averagePrice);

        log.info("Restaurant {} has {} published dishes with average price €{} → Price Range: {}",
                restaurantId.uuid(), publishedDishes.size(), averagePrice, priceRange);

        return priceRange;
    }

    // Calculates the average price of a list of dishes.
    private BigDecimal calculateAveragePrice(List<Dish> dishes) {
        if (dishes.isEmpty()) {
            return BigDecimal.ZERO;
        }

        BigDecimal totalPrice = dishes.stream()
                .map(Dish::getPrice)
                .map(BigDecimal::valueOf)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return totalPrice.divide(
                BigDecimal.valueOf(dishes.size()),
                2,
                RoundingMode.HALF_UP
        );
    }

    // get the average price of all published dishes for a restaurant.
    public BigDecimal getAverageDishPrice(RestaurantId restaurantId) {
        List<Dish> dishes = loadDishPort.loadAllByRestaurant(restaurantId);

        List<Dish> publishedDishes = dishes.stream()
                .filter(dish -> dish.getDishVisibility() == DishVisibility.PUBLISHED)
                .toList();

        return calculateAveragePrice(publishedDishes);
    }
}
