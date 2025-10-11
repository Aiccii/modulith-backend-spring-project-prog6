package be.kdg.backend.restaurant.core.dish;

import be.kdg.backend.restaurant.adapters.out.dish.DishJpaRepository;
import be.kdg.backend.restaurant.adapters.out.draftDish.DraftDishJpaRepository;
import be.kdg.backend.restaurant.domain.dish.*;
import be.kdg.backend.restaurant.domain.restaurant.RestaurantId;
import be.kdg.backend.restaurant.ports.in.dish.ApplyAllPendingChangesCommand;
import be.kdg.backend.restaurant.ports.in.dish.ApplyAllPendingChangesUseCase;
import be.kdg.backend.restaurant.ports.out.dish.LoadDishPort;
import be.kdg.backend.restaurant.ports.out.dish.UpdateDishPort;
import be.kdg.backend.restaurant.ports.out.dishDraft.DeleteDraftDishPort;
import be.kdg.backend.restaurant.ports.out.dishDraft.LoadDraftDishPort;
import be.kdg.backend.restaurant.ports.out.dishDraft.UpdateDraftDishPort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ApplyAllPendingChangesUseCaseImpl implements ApplyAllPendingChangesUseCase {

    private final LoadDishPort  loadDishPort;
    private final LoadDraftDishPort loadDraftDishPort;
    private final UpdateDishPort updateDishPort;
    private final UpdateDraftDishPort updateDraftDishPort;
    private final DeleteDraftDishPort  deleteDraftDishPort;


    public ApplyAllPendingChangesUseCaseImpl(LoadDishPort loadDishPort, LoadDraftDishPort loadDraftDishPort, UpdateDishPort updateDishPort, UpdateDraftDishPort updateDraftDishPort, DeleteDraftDishPort deleteDraftDishPort) {
        this.loadDishPort = loadDishPort;
        this.loadDraftDishPort = loadDraftDishPort;
        this.updateDishPort = updateDishPort;
        this.updateDraftDishPort = updateDraftDishPort;
        this.deleteDraftDishPort = deleteDraftDishPort;
    }

    /**
     * @param command
     */
    @Override
    public void applyAllPendingChanges(ApplyAllPendingChangesCommand command) {
        RestaurantId restaurantId = command.restaurantId();

        List<DraftDish> dishes = loadDraftDishPort.loadAllByRestaurant(restaurantId);
        List<DraftDish> draftDishes = loadDraftDishPort.loadAllByRestaurant(restaurantId);

        int activeCount = 0;

        for (DraftDish dish : draftDishes) {
            if (dish.getDishVisibility().equals(DishVisibility.PUBLISHED)) activeCount++;
        }

        if (activeCount > 10) {
            throw new RuntimeException("Active dishes cannot be more than 10");
        }



        List<DraftDish> toPublish = draftDishes.stream()
                .filter(d -> d.getDishStatusActions() == DishStatusActions.PENDING_CHANGES)
                .toList();


        int totalAfterPublishing = activeCount + toPublish.size();

        if (totalAfterPublishing > 16) {
            throw new RuntimeException("You can only have up to 10 active dishes.");
        }

        for (DraftDish draft : toPublish) {

            // to check wether the dish is a new draft or a draft of a released dish
            DishId id = draft.getBaseDishId() != null ? draft.getBaseDishId() : DishId.create();
            Dish newDish = new Dish(
                    id,
                    draft.getName(),
                    draft.getDishType(),
                    draft.getFoodTags(),
                    draft.getDescription(),
                    draft.getPrice(),
                    draft.getImageUrl(),
                    DishVisibility.PUBLISHED,
                    draft.getRestaurantId()
            );

            updateDishPort.update(newDish);
            deleteDraftDishPort.deleteDraftDish(draft);
        }


    }
}
