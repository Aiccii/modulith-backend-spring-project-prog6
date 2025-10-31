package be.kdg.backend.restaurant.adapters.in.controllers.dish;

import be.kdg.backend.restaurant.adapters.in.request.CreateDishRequest;
import be.kdg.backend.restaurant.adapters.in.request.ScheduleVisibilityChangeRequest;
import be.kdg.backend.restaurant.adapters.in.response.DishDto;
import be.kdg.backend.restaurant.domain.dish.Dish;
import be.kdg.backend.restaurant.domain.dish.DishId;
import be.kdg.backend.restaurant.domain.dish.VisibilityDateChanger;
import be.kdg.backend.restaurant.domain.owner.Owner;
import be.kdg.backend.restaurant.domain.owner.OwnerId;
import be.kdg.backend.restaurant.domain.restaurant.RestaurantId;
import be.kdg.backend.restaurant.ports.in.dish.*;
import be.kdg.backend.restaurant.ports.out.owner.LoadOwnerPort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.UUID;

@RestController
public class DishCommandController {


    private final CreateDishUseCase createDishUseCase;
    private final PublishDishUseCase publishDishUseCase;
    private final UnPublishDishUseCase unPublishDishUseCase;
    private final MarkDishOutOfStockUseCase markDishOutOfStockUseCase;
    private final ScheduleVisibilityChangeUseCase scheduleVisibilityChangeUseCase;
    private final LoadOwnerPort loadOwnerPort;

    public DishCommandController(CreateDishUseCase createDishUseCase, PublishDishUseCase publishDishUseCase, UnPublishDishUseCase unPublishDishUseCase, MarkDishOutOfStockUseCase markDishOutOfStockUseCase, ScheduleVisibilityChangeUseCase scheduleVisibilityChangeUseCase, LoadOwnerPort loadOwnerPort) {
        this.createDishUseCase = createDishUseCase;
        this.publishDishUseCase = publishDishUseCase;
        this.unPublishDishUseCase = unPublishDishUseCase;
        this.markDishOutOfStockUseCase = markDishOutOfStockUseCase;
        this.scheduleVisibilityChangeUseCase = scheduleVisibilityChangeUseCase;
        this.loadOwnerPort = loadOwnerPort;
    }

    //Helper method to get the restaurant ID for the authenticated owner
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


    @PostMapping("/create-dish")
    public ResponseEntity<DishDto> createDish(
            @RequestBody CreateDishRequest dishRequest,
            @AuthenticationPrincipal Jwt jwt) {

        // Extract owner ID from JWT token
        String ownerIdFromToken = jwt.getClaimAsString("sub");
        UUID ownerId = UUID.fromString(ownerIdFromToken);

        // Get restaurant ID from owner
        RestaurantId restaurantId = getRestaurantIdForOwner(ownerId);

        CreateDishCommand command = new CreateDishCommand(
                restaurantId,
                new Dish(
                        dishRequest.name(),
                        dishRequest.dishType(),
                        dishRequest.foodTags(),
                        dishRequest.description(),
                        dishRequest.price(),
                        dishRequest.imageUrl(),
                        dishRequest.dishVisibility(),
                        restaurantId
                ));

        Dish createdDish = createDishUseCase.createDish(command);

        DishDto response = DishDto.fromDomain(createdDish);
        return ResponseEntity.ok(response);

    }



    @PostMapping("/dishes/{dishId}/publish")
    public ResponseEntity<DishDto> publishDish(
            @PathVariable UUID dishId,
            @AuthenticationPrincipal Jwt jwt) {

        // Extract owner ID from JWT token
        String ownerIdFromToken = jwt.getClaimAsString("sub");
        UUID ownerId = UUID.fromString(ownerIdFromToken);

        // Get restaurant ID from owner
        RestaurantId restaurantId = getRestaurantIdForOwner(ownerId);

        Dish dish = publishDishUseCase.publishDish(new PublishDishCommand(restaurantId, new DishId(dishId)));
        return ResponseEntity.ok(DishDto.fromDomain(dish));
    }



    @PostMapping("/dishes/{dishId}/unpublish")
    public ResponseEntity<DishDto> unpublishDish(
            @PathVariable UUID dishId,
            @AuthenticationPrincipal Jwt jwt) {

        // Extract owner ID from JWT token
        String ownerIdFromToken = jwt.getClaimAsString("sub");
        UUID ownerId = UUID.fromString(ownerIdFromToken);

        // Get restaurant ID from owner
        RestaurantId restaurantId = getRestaurantIdForOwner(ownerId);

        Dish dish = unPublishDishUseCase.unPublishDish(new UnPublishDishCommand(restaurantId, new DishId(dishId)));
        return ResponseEntity.ok(DishDto.fromDomain(dish));
    }


    @PostMapping("/dishes/{dishId}/out-of-stock")
    public ResponseEntity<DishDto> MarkOutOfStock(
            @PathVariable UUID dishId,
            @AuthenticationPrincipal Jwt jwt) {

        // Extract owner ID from JWT token
        String ownerIdFromToken = jwt.getClaimAsString("sub");
        UUID ownerId = UUID.fromString(ownerIdFromToken);

        // Get restaurant ID from owner
        RestaurantId restaurantId = getRestaurantIdForOwner(ownerId);

        Dish dish = markDishOutOfStockUseCase.MarkDishOutOfStock(new MarkDishOutOfStockCommand(restaurantId, new DishId(dishId)));
        return ResponseEntity.ok(DishDto.fromDomain(dish));
    }


    @PostMapping("/dishes/schedule-visibility-change")
    public ResponseEntity<Map<String, Object>> scheduleVisibilityChange(
            @RequestBody ScheduleVisibilityChangeRequest request,
            @AuthenticationPrincipal Jwt jwt) {

        // Extract owner ID from JWT token
        String ownerIdFromToken = jwt.getClaimAsString("sub");
        UUID ownerId = UUID.fromString(ownerIdFromToken);

        // Get restaurant ID from owner
        RestaurantId restaurantId = getRestaurantIdForOwner(ownerId);

        ScheduleVisibilityChangeCommand command = new ScheduleVisibilityChangeCommand(
                restaurantId,
                new DishId(request.dishId()),
                request.action(),
                request.scheduledDate()
        );

        VisibilityDateChanger scheduled = scheduleVisibilityChangeUseCase.scheduleChange(command);

        return ResponseEntity.ok(Map.of(
                "id", scheduled.getId(),
                "dishId", scheduled.getDishId().uuid(),
                "action", scheduled.getDishStatusActions(),
                "scheduledDate", scheduled.getDate(),
                "message", "Visibility change scheduled successfully"
        ));
    }

}
