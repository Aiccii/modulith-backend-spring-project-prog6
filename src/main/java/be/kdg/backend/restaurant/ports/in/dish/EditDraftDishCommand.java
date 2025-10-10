package be.kdg.backend.restaurant.ports.in.dish;


import be.kdg.backend.restaurant.domain.dish.DraftDish;
import be.kdg.backend.restaurant.domain.restaurant.RestaurantId;
import org.springframework.util.Assert;

public record EditDraftDishCommand(RestaurantId restaurantId, DraftDish draftDish) {

    public EditDraftDishCommand {
        Assert.notNull(restaurantId, "restaurantId must not be null");
    }

}
