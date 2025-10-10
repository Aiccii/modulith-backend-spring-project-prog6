package be.kdg.backend.restaurant.ports.in.dish;

import be.kdg.backend.restaurant.domain.dish.DishId;
import be.kdg.backend.restaurant.domain.restaurant.RestaurantId;
import org.springframework.util.Assert;

public record MarkDishOutOfStockCommand(RestaurantId restaurantId, DishId dishId) {

    public MarkDishOutOfStockCommand {
        Assert.notNull(restaurantId, "restaurantId must not be null");
        Assert.notNull(dishId, "draftDishId must not be null");
    }

}
