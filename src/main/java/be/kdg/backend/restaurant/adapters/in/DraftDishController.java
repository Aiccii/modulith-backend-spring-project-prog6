package be.kdg.backend.restaurant.adapters.in;

import be.kdg.backend.restaurant.adapters.in.response.DraftDishDto;
import be.kdg.backend.restaurant.domain.dish.DraftDish;
import be.kdg.backend.restaurant.domain.dish.DraftDishId;
import be.kdg.backend.restaurant.ports.in.dish.EditDishDraftCommand;
import be.kdg.backend.restaurant.ports.in.dish.EditDishDraftUseCase;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
public class DraftDishController {

    private final EditDishDraftUseCase editDraftDishUseCase;

    public DraftDishController(EditDishDraftUseCase editDraftDishUseCase) {
        this.editDraftDishUseCase = editDraftDishUseCase;
    }


    // TODO : create a new unreleased draft and a draft from a released dish


    @PutMapping("/drafts/{draftId}/edit-draft")
    public ResponseEntity<DraftDishDto> editReleasedDraftDish(
            @PathVariable UUID draftId,
            @RequestBody DraftDishDto dto) {

        EditDishDraftCommand command = new EditDishDraftCommand(
                dto.restaurantId(),
                new DraftDish(
                        DraftDishId.of(draftId),
                        dto.baseDishId(),
                        dto.restaurantId(),
                        dto.name(),
                        dto.dishType(),
                        dto.foodTags(),
                        dto.description(),
                        dto.price(),
                        dto.imageUrl(),
                        dto.dishVisibility()
                ));


        DraftDish draft = editDraftDishUseCase.editDraftDish(command);
        return ResponseEntity.ok(DraftDishDto.fromDomain(draft));
    }




}


