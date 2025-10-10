package be.kdg.backend.restaurant.ports.in.dish;

import be.kdg.backend.restaurant.domain.dish.DishId;
import be.kdg.backend.restaurant.domain.restaurant.RestaurantId;
import org.springframework.util.Assert;

public record UnPublishDishCommand(RestaurantId restaurantId, DishId dishId) {

    public UnPublishDishCommand {
        Assert.notNull(restaurantId, "restaurantId must not be null");
    }

}
