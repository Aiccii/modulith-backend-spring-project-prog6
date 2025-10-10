package be.kdg.backend.restaurant.adapters.in;

import be.kdg.backend.restaurant.adapters.in.response.DishDraftDto;
import be.kdg.backend.restaurant.adapters.in.response.DishDto;
import be.kdg.backend.restaurant.domain.dish.DraftDish;
import be.kdg.backend.restaurant.ports.in.dish.EditDishDraftCommand;
import be.kdg.backend.restaurant.ports.in.dish.EditDishDraftUseCase;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
public class DraftDishController {

    private final EditDishDraftUseCase editDishDraftUseCase;

    public DraftDishController(EditDishDraftUseCase editDishDraftUseCase) {
        this.editDishDraftUseCase = editDishDraftUseCase;
    }



//    @PutMapping("/drafts/{draftId}/edit-draft")
//    public ResponseEntity<DishDraftDto> editDraftDish(@PathVariable UUID dishId,
//                                                      @RequestParam UUID restaurantId,
//                                                      @RequestBody DishDto dto) {
//
//        DraftDish draft = editDraftDishUseCase.editDraftDish(new EditDishDraftCommand(restaurantId, ));
//        return ResponseEntity.ok(DraftDishDto.fromDomain(draft));
//    }


}


