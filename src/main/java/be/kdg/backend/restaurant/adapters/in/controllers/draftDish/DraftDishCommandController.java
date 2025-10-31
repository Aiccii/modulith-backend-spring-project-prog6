package be.kdg.backend.restaurant.adapters.in.controllers.draftDish;

import be.kdg.backend.restaurant.adapters.in.request.CreateDraftDishRequest;
import be.kdg.backend.restaurant.adapters.in.response.DishDto;
import be.kdg.backend.restaurant.adapters.in.response.DraftDishDto;
import be.kdg.backend.restaurant.domain.dish.Dish;
import be.kdg.backend.restaurant.domain.dish.DraftDish;
import be.kdg.backend.restaurant.domain.dish.DraftDishId;
import be.kdg.backend.restaurant.domain.owner.Owner;
import be.kdg.backend.restaurant.domain.owner.OwnerId;
import be.kdg.backend.restaurant.domain.restaurant.RestaurantId;
import be.kdg.backend.restaurant.ports.in.dish.CreateDraftDishCommand;
import be.kdg.backend.restaurant.ports.in.dish.CreateDraftDishUseCase;
import be.kdg.backend.restaurant.ports.in.dish.EditDishDraftUseCase;
import be.kdg.backend.restaurant.ports.in.dish.EditDraftDishCommand;
import be.kdg.backend.restaurant.ports.in.dishDraft.PublishDraftDishCommand;
import be.kdg.backend.restaurant.ports.in.dishDraft.PublishDraftDishUseCase;
import be.kdg.backend.restaurant.ports.out.owner.LoadOwnerPort;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
public class DraftDishCommandController {

    private final EditDishDraftUseCase editDraftDishUseCase;
    private final CreateDraftDishUseCase createDraftDishUseCase;
    private final PublishDraftDishUseCase publishDraftDishUseCase;
    private final LoadOwnerPort loadOwnerPort;

    public DraftDishCommandController(EditDishDraftUseCase editDraftDishUseCase,
                                     CreateDraftDishUseCase createDraftDishUseCase,
                                     PublishDraftDishUseCase publishDraftDishUseCase,
                                     LoadOwnerPort loadOwnerPort) {
        this.editDraftDishUseCase = editDraftDishUseCase;
        this.createDraftDishUseCase = createDraftDishUseCase;
        this.publishDraftDishUseCase = publishDraftDishUseCase;
        this.loadOwnerPort = loadOwnerPort;
    }

    /**
     * Helper method to get the restaurant ID for the authenticated owner
     */
    private RestaurantId getRestaurantIdForOwner(UUID ownerId) {
        Owner owner = loadOwnerPort.loadById(OwnerId.of(ownerId))
                .orElseThrow(() -> new IllegalStateException("Owner not found. Please create owner first."));

        if (owner.getRestaurantId() == null) {
            throw new IllegalStateException("Owner has no restaurant. Please create restaurant first.");
        }

        return owner.getRestaurantId();
    }


    @PostMapping("/create-draft-dish")
    public ResponseEntity<DraftDishDto> createDraftDish(
            @RequestBody CreateDraftDishRequest request,
            @AuthenticationPrincipal Jwt jwt) {

        // Extract owner ID from JWT token
        String ownerIdFromToken = jwt.getClaimAsString("sub");
        UUID ownerId = UUID.fromString(ownerIdFromToken);

        // Get restaurant ID from owner
        RestaurantId restaurantId = getRestaurantIdForOwner(ownerId);

        CreateDraftDishCommand command = new CreateDraftDishCommand(
                restaurantId,
                new DraftDish(
                        request.baseDishId(),
                        restaurantId,
                        request.name(),
                        request.dishType(),
                        request.foodTags(),
                        request.description(),
                        request.price(),
                        request.imageUrl(),
                        request.dishStatusActions()
                )
        );

        DraftDish createdDraftDish = createDraftDishUseCase.createDish(command);
        DraftDishDto response = DraftDishDto.fromDomain(createdDraftDish);

        return ResponseEntity.ok(response);
    }



    @PutMapping("/drafts/{draftId}/edit-draft")
    public ResponseEntity<DraftDishDto> editReleasedDraftDish(
            @PathVariable UUID draftId,
            @RequestBody DraftDishDto dto,
            @AuthenticationPrincipal Jwt jwt) {

        // Extract owner ID from JWT token
        String ownerIdFromToken = jwt.getClaimAsString("sub");
        UUID ownerId = UUID.fromString(ownerIdFromToken);

        // Get restaurant ID from owner
        RestaurantId restaurantId = getRestaurantIdForOwner(ownerId);

        EditDraftDishCommand command = new EditDraftDishCommand(
                restaurantId,
                new DraftDish(
                        DraftDishId.of(draftId),
                        dto.baseDishId(),
                        restaurantId,
                        dto.name(),
                        dto.dishType(),
                        dto.foodTags(),
                        dto.description(),
                        dto.price(),
                        dto.imageUrl(),
                        dto.dishVisibility(),
                        dto.draftDishStatusActions()
                ));


        DraftDish draft = editDraftDishUseCase.editDraftDish(command);
        return ResponseEntity.ok(DraftDishDto.fromDomain(draft));
    }

    @PostMapping("/draft-dishes/{draftDishId}/publish")
    public ResponseEntity<DishDto> publishDraftDish(
            @PathVariable UUID draftDishId,
            @AuthenticationPrincipal Jwt jwt) {

        String ownerIdFromToken = jwt.getClaimAsString("sub");
        UUID ownerId = UUID.fromString(ownerIdFromToken);
        RestaurantId restaurantId = getRestaurantIdForOwner(ownerId);

        Dish dish = publishDraftDishUseCase.publishDraftDish(
                new PublishDraftDishCommand(restaurantId, DraftDishId.of(draftDishId))
        );

        return ResponseEntity.ok(DishDto.fromDomain(dish));
    }

}
