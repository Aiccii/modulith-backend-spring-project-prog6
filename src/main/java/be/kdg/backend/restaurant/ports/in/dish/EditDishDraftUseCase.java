package be.kdg.backend.restaurant.ports.in.dish;

import be.kdg.backend.restaurant.domain.dish.DraftDish;


public interface EditDishDraftUseCase {
    DraftDish editDraftDish(EditDishDraftCommand command);
}
