package be.kdg.backend.restaurant.ports.in.dish;


import be.kdg.backend.restaurant.domain.dish.DraftDish;
import be.kdg.backend.restaurant.domain.dish.DraftDishId;
import be.kdg.backend.restaurant.domain.restaurant.RestaurantId;
import org.springframework.util.Assert;

public record EditDishDraftCommand(RestaurantId restaurantId, DraftDish draftDish) {

    public EditDishDraftCommand {
        Assert.notNull(restaurantId, "restaurantId must not be null");
    }

}
