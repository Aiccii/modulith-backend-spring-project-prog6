package be.kdg.backend.restaurant.adapters.in.controllers.draftDish;


import be.kdg.backend.restaurant.domain.dish.DraftDish;
import be.kdg.backend.restaurant.domain.dish.DraftDishId;
import be.kdg.backend.restaurant.domain.owner.Owner;
import be.kdg.backend.restaurant.domain.owner.OwnerId;
import be.kdg.backend.restaurant.domain.restaurant.RestaurantId;
import be.kdg.backend.restaurant.ports.out.dishDraft.LoadDraftDishPort;
import be.kdg.backend.restaurant.ports.out.owner.LoadOwnerPort;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

@RestController
public class DraftDishQueryController {

    private final LoadDraftDishPort loadDraftDishPort;
    private final LoadOwnerPort loadOwnerPort;


    public DraftDishQueryController(LoadDraftDishPort loadDraftDishPort, LoadOwnerPort loadOwnerPort) {
        this.loadDraftDishPort = loadDraftDishPort;
        this.loadOwnerPort = loadOwnerPort;
    }


    private RestaurantId getRestaurantIdForOwner(UUID ownerId) {
        Owner owner = loadOwnerPort.loadById(OwnerId.of(ownerId))
                .orElseThrow(() -> {
                    System.err.println("Owner not found in database: " + ownerId);
                    System.err.println("Did you run /create-owner endpoint first?");
                    return new IllegalStateException("Owner not found. Please create owner first.");
                });

        if (owner.getRestaurantId() == null) {
            System.err.println("Owner " + ownerId + " exists but has no restaurant assigned");
            System.err.println("Did you run /create-restaurant endpoint first?");
            throw new IllegalStateException("Owner has no restaurant. Please create restaurant first.");
        }

        System.out.println("Retrieved restaurant " + owner.getRestaurantId().uuid() + " for owner " + ownerId);
        return owner.getRestaurantId();
    }


    @GetMapping("/draft-dishes/{draft-dish-id}")
    public ResponseEntity<DraftDish> getDraftDish(@PathVariable("draft-dish-id") UUID draftDishId) {
        return ResponseEntity.of(loadDraftDishPort.loadById(DraftDishId.of(draftDishId)));
    }


    @GetMapping("/draft-dishes")
    public ResponseEntity<List<DraftDish>> getAllDraftDishes(@AuthenticationPrincipal Jwt jwt) {
        String ownerIdFromToken = jwt.getClaimAsString("sub");
        UUID ownerId = UUID.fromString(ownerIdFromToken);

        // Get restaurant ID from owner
        RestaurantId restaurantId = getRestaurantIdForOwner(ownerId);

        List<DraftDish> draftDishes = loadDraftDishPort.loadAllByRestaurant(restaurantId);
        return ResponseEntity.of(Optional.of(Objects.requireNonNullElseGet(draftDishes, List::of)));
    }



}
