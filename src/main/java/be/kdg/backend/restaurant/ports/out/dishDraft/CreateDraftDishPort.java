package be.kdg.backend.restaurant.ports.out.dishDraft;

import be.kdg.backend.restaurant.domain.dish.Dish;
import be.kdg.backend.restaurant.domain.dish.DraftDish;

public interface CreateDraftDishPort {
    DraftDish create(DraftDish draftDish);
}
