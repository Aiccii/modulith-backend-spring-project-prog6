package be.kdg.backend.restaurant.adapters.in.controllers.restaurant;

import be.kdg.backend.restaurant.adapters.in.request.CreateRestaurantRequest;
import be.kdg.backend.restaurant.adapters.in.response.RestaurantDto;
import be.kdg.backend.restaurant.domain.owner.Owner;
import be.kdg.backend.restaurant.domain.owner.OwnerId;
import be.kdg.backend.restaurant.domain.restaurant.Restaurant;
import be.kdg.backend.restaurant.domain.restaurant.RestaurantId;
import be.kdg.backend.restaurant.ports.in.dish.ApplyAllPendingChangesCommand;
import be.kdg.backend.restaurant.ports.in.dish.ApplyAllPendingChangesUseCase;
import be.kdg.backend.restaurant.ports.in.restaurant.*;
import be.kdg.backend.restaurant.ports.out.owner.LoadOwnerPort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.UUID;

@RestController
public class RestaurantCommandController {


    private final CreateRestaurantUseCase createRestaurantUseCase;
    private final ApplyAllPendingChangesUseCase applyAllPendingChangesUseCase;
    private final ManualRestaurantControlUseCase manualRestaurantControlUseCase;
    private final LoadOwnerPort loadOwnerPort;


    public RestaurantCommandController(CreateRestaurantUseCase createRestaurantUseCase, ApplyAllPendingChangesUseCase applyAllPendingChangesUseCase, ManualRestaurantControlUseCase manualRestaurantControlUseCase, LoadOwnerPort loadOwnerPort) {
        this.createRestaurantUseCase = createRestaurantUseCase;
        this.applyAllPendingChangesUseCase = applyAllPendingChangesUseCase;
        this.manualRestaurantControlUseCase = manualRestaurantControlUseCase;
        this.loadOwnerPort = loadOwnerPort;
    }

    // Helper method to get the restaurant ID for the authenticated owner
    private RestaurantId getRestaurantIdForOwner(UUID ownerId) {
        Owner owner = loadOwnerPort.loadById(OwnerId.of(ownerId))
                .orElseThrow(() -> new IllegalStateException("Owner not found. Please create owner first."));

        if (owner.getRestaurantId() == null) {
            throw new IllegalStateException("Owner has no restaurant. Please create restaurant first.");
        }

        return owner.getRestaurantId();
    }


    @PostMapping("/create-restaurant")
    public ResponseEntity<RestaurantDto> createRestaurant(
            @RequestBody CreateRestaurantRequest restaurantDto,
            @AuthenticationPrincipal Jwt jwt) {

        // Extract owner ID from JWT token's "sub" (subject) claim
        // The "sub" claim contains the unique user identifier from Keycloak
        String ownerIdFromToken = jwt.getClaimAsString("sub");
        UUID ownerId = UUID.fromString(ownerIdFromToken);

        CreateRestaurantCommand command = new CreateRestaurantCommand(
                OwnerId.of(ownerId),
                new Restaurant(
                        restaurantDto.name(),
                        restaurantDto.address(),
                        restaurantDto.email(),
                        restaurantDto.imageUrl(),
                        restaurantDto.cuisineType(),
                        restaurantDto.preparationTimeInMinutes(),
                        restaurantDto.openingHoursSchedule(),
                        restaurantDto.priceRange()
                ));

        Restaurant createdRestaurant = createRestaurantUseCase.createRestaurant(command);

        RestaurantDto response = RestaurantDto.fromDomain(createdRestaurant);
        return ResponseEntity.ok(response);
    }


    @PostMapping("/apply-pending-changes")
    public ResponseEntity<Void> applyAllPendingChanges(@AuthenticationPrincipal Jwt jwt) {

        // Extract owner ID from JWT token
        String ownerIdFromToken = jwt.getClaimAsString("sub");
        UUID ownerId = UUID.fromString(ownerIdFromToken);

        // Get restaurant ID from owner
        RestaurantId restaurantId = getRestaurantIdForOwner(ownerId);

        ApplyAllPendingChangesCommand command = new ApplyAllPendingChangesCommand(restaurantId);
        try {
            applyAllPendingChangesUseCase.applyAllPendingChanges(command);
            return ResponseEntity.ok().build();
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(null);
        }
    }

    @PostMapping("/restaurants/manually-open")
    public ResponseEntity<Map<String, Object>> manuallyOpenRestaurant(@AuthenticationPrincipal Jwt jwt) {

        // Extract owner ID from JWT token
        String ownerIdFromToken = jwt.getClaimAsString("sub");
        UUID ownerId = UUID.fromString(ownerIdFromToken);

        // Get restaurant ID from owner
        RestaurantId restaurantId = getRestaurantIdForOwner(ownerId);

        ManuallyOpenRestaurantCommand command = new ManuallyOpenRestaurantCommand(restaurantId);
        Restaurant restaurant = manualRestaurantControlUseCase.manuallyOpen(command);

        return ResponseEntity.ok(Map.of(
                "restaurantId", restaurant.getId().uuid(),
                "name", restaurant.getName(),
                "isOpen", restaurant.isOpen(),
                "manuallyOpen", restaurant.isManuallyOpen(),
                "manualOverrideActive", restaurant.isManualOverrideActive(),
                "message", "Restaurant manually opened"
        ));
    }

    @PostMapping("/restaurants/manually-close")
    public ResponseEntity<Map<String, Object>> manuallyCloseRestaurant(@AuthenticationPrincipal Jwt jwt) {

        // Extract owner ID from JWT token
        String ownerIdFromToken = jwt.getClaimAsString("sub");
        UUID ownerId = UUID.fromString(ownerIdFromToken);

        // Get restaurant ID from owner
        RestaurantId restaurantId = getRestaurantIdForOwner(ownerId);

        ManuallyCloseRestaurantCommand command = new ManuallyCloseRestaurantCommand(restaurantId);
        Restaurant restaurant = manualRestaurantControlUseCase.manuallyClose(command);

        return ResponseEntity.ok(Map.of(
                "restaurantId", restaurant.getId().uuid(),
                "name", restaurant.getName(),
                "isOpen", restaurant.isOpen(),
                "manuallyOpen", restaurant.isManuallyOpen(),
                "manualOverrideActive", restaurant.isManualOverrideActive(),
                "message", "Restaurant manually closed"
        ));
    }

    @PostMapping("/restaurants/clear-manual-override")
    public ResponseEntity<Map<String, Object>> clearManualOverride(@AuthenticationPrincipal Jwt jwt) {

        // Extract owner ID from JWT token
        String ownerIdFromToken = jwt.getClaimAsString("sub");
        UUID ownerId = UUID.fromString(ownerIdFromToken);

        // Get restaurant ID from owner
        RestaurantId restaurantId = getRestaurantIdForOwner(ownerId);

        ClearManualOverrideCommand command = new ClearManualOverrideCommand(restaurantId);
        Restaurant restaurant = manualRestaurantControlUseCase.clearManualOverride(command);

        return ResponseEntity.ok(Map.of(
                "restaurantId", restaurant.getId().uuid(),
                "name", restaurant.getName(),
                "isOpen", restaurant.isOpen(),
                "manualOverrideActive", restaurant.isManualOverrideActive(),
                "message", "Manual override cleared, restaurant following scheduled hours"
        ));
    }


}
