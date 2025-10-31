package be.kdg.backend.restaurant.ports.in.dishDraft;

import be.kdg.backend.restaurant.domain.dish.DraftDish;

public interface UpdateDishStatusActionUseCase {
    DraftDish updateDishStatusAction(UpdateDishStatusActionCommand command);
}
