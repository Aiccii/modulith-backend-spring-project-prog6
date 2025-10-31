package be.kdg.backend.restaurant.ports.in.dishDraft;

import be.kdg.backend.restaurant.domain.dish.Dish;

public interface PublishDraftDishUseCase {
    Dish publishDraftDish(PublishDraftDishCommand command);
}
