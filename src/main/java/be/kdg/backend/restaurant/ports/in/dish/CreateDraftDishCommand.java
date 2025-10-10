package be.kdg.backend.restaurant.ports.in.dish;

import be.kdg.backend.restaurant.domain.dish.DraftDish;
import be.kdg.backend.restaurant.domain.restaurant.RestaurantId;
import org.springframework.util.Assert;

public record CreateDraftDishCommand(RestaurantId restaurantId, DraftDish draftDish) {

    public CreateDraftDishCommand {
        Assert.notNull(restaurantId, "restaurantId must not be null");
    }

}
