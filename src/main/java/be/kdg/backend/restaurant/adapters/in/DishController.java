package be.kdg.backend.restaurant.adapters.in;

import be.kdg.backend.restaurant.adapters.in.request.CreateDishRequest;
import be.kdg.backend.restaurant.adapters.in.response.DishDto;
import be.kdg.backend.restaurant.domain.dish.Dish;
import be.kdg.backend.restaurant.domain.dish.DishId;
import be.kdg.backend.restaurant.domain.dish.DraftDish;
import be.kdg.backend.restaurant.domain.restaurant.RestaurantId;
import be.kdg.backend.restaurant.ports.in.dish.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
public class DishController {

    private final CreateDishUseCase createDishUseCase;
    private final PublishDishUseCase publishDishUseCase;
    private final UnPublishDishUseCase unPublishDishUseCase;
    private final MarkDishOutOfStockUseCase markDishOutOfStockUseCase;
    private final EditDishDraftUseCase editDraftDishUseCase;

    public DishController(CreateDishUseCase createDishUseCase, PublishDishUseCase publishDishUseCase, UnPublishDishUseCase unPublishDishUseCase, MarkDishOutOfStockUseCase markDishOutOfStockUseCase, EditDishDraftUseCase editDraftDishUseCase) {
        this.createDishUseCase = createDishUseCase;
        this.publishDishUseCase = publishDishUseCase;
        this.unPublishDishUseCase = unPublishDishUseCase;
        this.markDishOutOfStockUseCase = markDishOutOfStockUseCase;
        this.editDraftDishUseCase = editDraftDishUseCase;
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










}
