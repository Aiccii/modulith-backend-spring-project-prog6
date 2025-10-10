package be.kdg.backend.restaurant.ports.in.dish;

import be.kdg.backend.restaurant.domain.dish.DraftDish;

public interface CreateDraftDishUseCase {
    DraftDish createDish(CreateDraftDishCommand command);
}
