package be.kdg.backend.restaurant.adapters.in.controllers.dish;

import be.kdg.backend.restaurant.adapters.in.request.CreateDishRequest;
import be.kdg.backend.restaurant.adapters.in.request.ScheduleVisibilityChangeRequest;
import be.kdg.backend.restaurant.adapters.in.response.DishDto;
import be.kdg.backend.restaurant.domain.dish.Dish;
import be.kdg.backend.restaurant.domain.dish.DishId;
import be.kdg.backend.restaurant.domain.dish.VisibilityDateChanger;
import be.kdg.backend.restaurant.domain.restaurant.RestaurantId;
import be.kdg.backend.restaurant.ports.in.dish.*;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.UUID;

@RestController
@PreAuthorize("hasRole('owner')")
public class DishCommandController {


    private final CreateDishUseCase createDishUseCase;
    private final PublishDishUseCase publishDishUseCase;
    private final UnPublishDishUseCase unPublishDishUseCase;
    private final MarkDishOutOfStockUseCase markDishOutOfStockUseCase;
    private final EditDishDraftUseCase editDraftDishUseCase;
    private final ScheduleVisibilityChangeUseCase scheduleVisibilityChangeUseCase;

    public DishCommandController(CreateDishUseCase createDishUseCase, PublishDishUseCase publishDishUseCase, UnPublishDishUseCase unPublishDishUseCase, MarkDishOutOfStockUseCase markDishOutOfStockUseCase, EditDishDraftUseCase editDraftDishUseCase, ScheduleVisibilityChangeUseCase scheduleVisibilityChangeUseCase) {
        this.createDishUseCase = createDishUseCase;
        this.publishDishUseCase = publishDishUseCase;
        this.unPublishDishUseCase = unPublishDishUseCase;
        this.markDishOutOfStockUseCase = markDishOutOfStockUseCase;
        this.editDraftDishUseCase = editDraftDishUseCase;
        this.scheduleVisibilityChangeUseCase = scheduleVisibilityChangeUseCase;
    }


    @PostMapping("/create-dish")
    public ResponseEntity<DishDto> createDish(@RequestBody CreateDishRequest dishRequest) {
        CreateDishCommand command = new CreateDishCommand(
                dishRequest.restaurantId(),
                new Dish(
                        dishRequest.name(),
                        dishRequest.dishType(),
                        dishRequest.foodTags(),
                        dishRequest.description(),
                        dishRequest.price(),
                        dishRequest.imageUrl(),
                        dishRequest.dishVisibility(),
                        dishRequest.restaurantId()
                ));

        Dish createdDish = createDishUseCase.createDish(command);

        DishDto response = DishDto.fromDomain(createdDish);
        return ResponseEntity.ok(response);

    }



    @PostMapping("/dishes/{dishId}/publish")
    public ResponseEntity<DishDto> publishDish(
            @PathVariable UUID dishId,
            @RequestParam UUID restaurantId) {

        Dish dish = publishDishUseCase.publishDish(new PublishDishCommand(RestaurantId.of(restaurantId), new DishId(dishId)));
        return ResponseEntity.ok(DishDto.fromDomain(dish));
    }



    @PostMapping("/dishes/{dishId}/unpublish")
    public ResponseEntity<DishDto> unpublishDish(
            @PathVariable UUID dishId,
            @RequestParam UUID restaurantId) {

        Dish dish = unPublishDishUseCase.unPublishDish(new UnPublishDishCommand(RestaurantId.of(restaurantId), new DishId(dishId)));
        return ResponseEntity.ok(DishDto.fromDomain(dish));
    }


    @PostMapping("/dishes/{dishId}/out-of-stock")
    public ResponseEntity<DishDto> MarkOutOfStock(
            @PathVariable UUID dishId,
            @RequestParam UUID restaurantId) {

        Dish dish = markDishOutOfStockUseCase.MarkDishOutOfStock(new MarkDishOutOfStockCommand(RestaurantId.of(restaurantId), new DishId(dishId)));
        return ResponseEntity.ok(DishDto.fromDomain(dish));
    }

    @PostMapping("/dishes/schedule-visibility-change")
    public ResponseEntity<Map<String, Object>> scheduleVisibilityChange(
            @RequestBody ScheduleVisibilityChangeRequest request) {

        ScheduleVisibilityChangeCommand command = new ScheduleVisibilityChangeCommand(
                RestaurantId.of(request.restaurantId()),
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
