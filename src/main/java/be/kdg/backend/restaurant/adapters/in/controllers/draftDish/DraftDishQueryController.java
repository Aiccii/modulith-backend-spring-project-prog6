package be.kdg.backend.restaurant.adapters.in.controllers.draftDish;


import be.kdg.backend.restaurant.domain.dish.DraftDish;
import be.kdg.backend.restaurant.domain.dish.DraftDishId;
import be.kdg.backend.restaurant.ports.out.dishDraft.LoadDraftDishPort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
public class DraftDishQueryController {

    private final LoadDraftDishPort loadDraftDishPort;

    public DraftDishQueryController(LoadDraftDishPort loadDraftDishPort) {
        this.loadDraftDishPort = loadDraftDishPort;
    }


    @GetMapping("/draft-dish/{draft-dish-id}")
    public ResponseEntity<DraftDish> getDraftDish(@PathVariable("draft-dish-id") UUID draftDishId) {
        return ResponseEntity.of(loadDraftDishPort.loadById(DraftDishId.of(draftDishId)));
    }



    @GetMapping("/all-draft-dishes")
    public ResponseEntity<List<DraftDish>> getAllDraftDishes() {
        return ResponseEntity.of(Optional.ofNullable(loadDraftDishPort.loadAll()));
    }

}
