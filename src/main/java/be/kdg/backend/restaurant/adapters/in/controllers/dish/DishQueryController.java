package be.kdg.backend.restaurant.adapters.in.controllers.dish;

import be.kdg.backend.restaurant.domain.dish.Dish;
import be.kdg.backend.restaurant.domain.dish.DishId;
import be.kdg.backend.restaurant.ports.out.dish.LoadDishPort;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
public class DishQueryController {

    private final LoadDishPort loadDishPort;

    public DishQueryController(LoadDishPort loadDishPort) {
        this.loadDishPort = loadDishPort;
    }


    @GetMapping("/dishes/{dish-id}")
    @PreAuthorize("permitAll()")
    public ResponseEntity<Dish> getDish(@PathVariable("dish-id") UUID dishId) {
        return ResponseEntity.of(loadDishPort.loadById(DishId.of(dishId)));
    }



    @GetMapping("/all-dishes")
    @PreAuthorize("permitAll()")
    public ResponseEntity<List<Dish>> getAllDishes() {
        return ResponseEntity.of(Optional.ofNullable(loadDishPort.loadAll()));
    }

}
