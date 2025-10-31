package be.kdg.backend.restaurant.ports.in.dishDraft;

import be.kdg.backend.restaurant.domain.dish.DishStatusActions;
import be.kdg.backend.restaurant.domain.dish.DraftDishId;

public record UpdateDishStatusActionCommand(
        DraftDishId draftDishId,
        DishStatusActions dishStatusActions
) {
}
