package be.kdg.backend.restaurant.core.dishDraft;

import be.kdg.backend.restaurant.domain.dish.*;
import be.kdg.backend.restaurant.ports.in.dishDraft.PublishDraftDishCommand;
import be.kdg.backend.restaurant.ports.in.dishDraft.PublishDraftDishUseCase;
import be.kdg.backend.restaurant.ports.out.dish.LoadDishPort;
import be.kdg.backend.restaurant.ports.out.dish.UpdateDishPort;
import be.kdg.backend.restaurant.ports.out.dishDraft.DeleteDraftDishPort;
import be.kdg.backend.restaurant.ports.out.dishDraft.LoadDraftDishPort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class PublishDraftDishUseCaseImpl implements PublishDraftDishUseCase {

    private final LoadDraftDishPort loadDraftDishPort;
    private final UpdateDishPort updateDishPort;
    private final DeleteDraftDishPort deleteDraftDishPort;
    private final LoadDishPort loadDishPort;

    public PublishDraftDishUseCaseImpl(LoadDraftDishPort loadDraftDishPort,
                                       UpdateDishPort updateDishPort,
                                       DeleteDraftDishPort deleteDraftDishPort,
                                       LoadDishPort loadDishPort) {
        this.loadDraftDishPort = loadDraftDishPort;
        this.updateDishPort = updateDishPort;
        this.deleteDraftDishPort = deleteDraftDishPort;
        this.loadDishPort = loadDishPort;
    }

    @Override
    public Dish publishDraftDish(PublishDraftDishCommand command) {
        DraftDish draftDish = loadDraftDishPort.loadById(command.draftDishId())
                .orElseThrow(() -> new IllegalArgumentException("Draft dish not found"));

        // Create or update the published dish from draft
        DishId dishId = draftDish.getBaseDishId() != null ? draftDish.getBaseDishId() : DishId.create();

        // Check if this is a new dish (no baseDishId) or an edit of existing dish
        if (draftDish.getBaseDishId() == null) {
            // New dish - check the 10 published dishes limit
            long publishedCount = loadDishPort.countPublishedDishesByRestaurant(command.restaurantId());
            if (publishedCount >= 10) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Cannot publish draft dish: Maximum of 10 published dishes reached for this restaurant");
            }
        } else {
            // Editing existing dish - check if it was previously published
            Dish existingDish = loadDishPort.loadById(draftDish.getBaseDishId()).orElse(null);
            if (existingDish != null && existingDish.getDishVisibility() != DishVisibility.PUBLISHED) {
                // If the existing dish wasn't published, check the limit
                long publishedCount = loadDishPort.countPublishedDishesByRestaurant(command.restaurantId());
                if (publishedCount >= 10) {
                    throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                        "Cannot publish draft dish: Maximum of 10 published dishes reached for this restaurant");
                }
            }
        }

        Dish publishedDish = new Dish(
                dishId,
                draftDish.getName(),
                draftDish.getDishType(),
                draftDish.getFoodTags(),
                draftDish.getDescription(),
                draftDish.getPrice(),
                draftDish.getImageUrl(),
                DishVisibility.PUBLISHED,
                command.restaurantId()
        );

        updateDishPort.update(publishedDish);
        deleteDraftDishPort.deleteDraftDish(draftDish);

        return publishedDish;
    }
}
