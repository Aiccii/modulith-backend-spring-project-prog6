package be.kdg.backend.restaurant.core.dish;

import be.kdg.backend.restaurant.domain.dish.DraftDish;
import be.kdg.backend.restaurant.ports.in.dish.EditDraftDishCommand;
import be.kdg.backend.restaurant.ports.in.dish.EditDishDraftUseCase;
import be.kdg.backend.restaurant.ports.out.dishDraft.LoadDraftDishPort;
import be.kdg.backend.restaurant.ports.out.dishDraft.UpdateDraftDishPort;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
@Slf4j
public class EditDishDraftUseCaseImpl implements EditDishDraftUseCase {

    private final LoadDraftDishPort loadDraftDishPort;
    private final UpdateDraftDishPort updateDraftDishPort;

    public EditDishDraftUseCaseImpl(LoadDraftDishPort loadDraftDishPort, UpdateDraftDishPort updateDraftDishPort) {
        this.loadDraftDishPort = loadDraftDishPort;
        this.updateDraftDishPort = updateDraftDishPort;
    }

    /**
     * @param command
     * @return
     */
    @Override
    public DraftDish editDraftDish(EditDraftDishCommand command) {
        DraftDish draftDish = loadDraftDishPort.loadById(command.draftDish().getId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        if (draftDish.getRestaurantId().equals(command.restaurantId())) {
            updateDraftDishPort.update(new DraftDish(
                    command.draftDish().getId(),
                    command.draftDish().getBaseDishId() != null
                            ? command.draftDish().getBaseDishId() : null,
                    command.draftDish().getRestaurantId(),
                    command.draftDish().getName(),
                    command.draftDish().getDishType(),
                    command.draftDish().getFoodTags(),
                    command.draftDish().getDescription(),
                    command.draftDish().getPrice(),
                    command.draftDish().getImageUrl(),
                    command.draftDish().getDishVisibility(),
                    command.draftDish().getDishStatusActions()
            ));
        }else {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Draft Dish does not belong to this restaurant");
        }

        return draftDish;
    }





}
