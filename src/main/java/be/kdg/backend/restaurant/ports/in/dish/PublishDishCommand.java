package be.kdg.backend.restaurant.ports.in.dish;

import be.kdg.backend.restaurant.domain.dish.DishId;
import be.kdg.backend.restaurant.domain.restaurant.RestaurantId;
import org.springframework.util.Assert;

public record PublishDishCommand(RestaurantId restaurantId, DishId dishId) {

    public PublishDishCommand {
        Assert.notNull(restaurantId, "restaurantId must not be null");
    }
}
