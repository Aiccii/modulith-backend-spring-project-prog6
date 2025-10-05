package be.kdg.backend.restaurant.adapters.in;

import be.kdg.backend.restaurant.adapters.in.response.DishDto;
import be.kdg.backend.restaurant.adapters.in.response.OwnerDto;
import be.kdg.backend.restaurant.domain.dish.Dish;
import be.kdg.backend.restaurant.domain.owner.Owner;
import be.kdg.backend.restaurant.ports.in.dish.CreateDishCommand;
import be.kdg.backend.restaurant.ports.in.dish.CreateDishUseCase;
import be.kdg.backend.restaurant.ports.in.owner.CreateOwnerCommand;
import be.kdg.backend.restaurant.ports.in.owner.CreateOwnerUseCase;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DishController {

    private final CreateDishUseCase createDishUseCase;

    public DishController(CreateDishUseCase createDishUseCase) {
        this.createDishUseCase = createDishUseCase;
    }

    @PostMapping("/create-dish")
    public ResponseEntity<DishDto> createDish(@RequestBody DishDto dishDto) {
        CreateDishCommand command = new CreateDishCommand(new Dish(
                dishDto.name(),
                dishDto.dishType(),
                dishDto.foodTags(),
                dishDto.description(),
                dishDto.price(),
                dishDto.imageUrl(),
                dishDto.dishVisibility()
        ));

        Dish createdDish = createDishUseCase.createDish(command);

        DishDto response = DishDto.fromDomain(createdDish);
        return ResponseEntity.ok(response);


    }




}
