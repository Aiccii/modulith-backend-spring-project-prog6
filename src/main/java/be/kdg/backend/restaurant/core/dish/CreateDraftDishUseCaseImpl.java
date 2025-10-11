package be.kdg.backend.restaurant.core.dish;

import be.kdg.backend.restaurant.domain.dish.DishId;
import be.kdg.backend.restaurant.domain.dish.DraftDish;
import be.kdg.backend.restaurant.domain.dish.DraftDishId;
import be.kdg.backend.restaurant.ports.in.dish.CreateDraftDishUseCase;
import be.kdg.backend.restaurant.ports.in.dish.CreateDraftDishCommand;
import be.kdg.backend.restaurant.ports.out.dishDraft.CreateDraftDishPort;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class CreateDraftDishUseCaseImpl implements CreateDraftDishUseCase {

    private final CreateDraftDishPort createDraftDishPort;

    public CreateDraftDishUseCaseImpl(CreateDraftDishPort createDraftDishPort) {
        this.createDraftDishPort = createDraftDishPort;
    }

    /**
     * @param command
     * @return
     */
    @Override
    public DraftDish createDish(CreateDraftDishCommand command) {
        log.info("Creating a draft dish {}", command);

        DraftDish draftDish = new DraftDish(
                command.draftDish().getBaseDishId(),
                command.draftDish().getRestaurantId(),
                command.draftDish().getName(),
                command.draftDish().getDishType(),
                command.draftDish().getFoodTags(),
                command.draftDish().getDescription(),
                command.draftDish().getPrice(),
                command.draftDish().getImageUrl(),
                command.draftDish().getDishStatusActions()
        );

        return this.createDraftDishPort.create(draftDish);

    }
}
