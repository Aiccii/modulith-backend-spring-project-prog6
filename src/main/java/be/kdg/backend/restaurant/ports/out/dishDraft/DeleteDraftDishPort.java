package be.kdg.backend.restaurant.ports.out.dishDraft;

import be.kdg.backend.restaurant.domain.dish.Dish;
import be.kdg.backend.restaurant.domain.dish.DraftDish;

public interface DeleteDraftDishPort {
    void deleteDraftDish(DraftDish Draftdish);
}
