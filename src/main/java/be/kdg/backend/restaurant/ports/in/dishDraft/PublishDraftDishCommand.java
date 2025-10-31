package be.kdg.backend.restaurant.ports.in.dishDraft;

import be.kdg.backend.restaurant.domain.dish.DraftDishId;
import be.kdg.backend.restaurant.domain.restaurant.RestaurantId;

public record PublishDraftDishCommand(
        RestaurantId restaurantId,
        DraftDishId draftDishId
) {
}
