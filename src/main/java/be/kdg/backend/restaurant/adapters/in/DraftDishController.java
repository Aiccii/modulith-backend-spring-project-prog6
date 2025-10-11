package be.kdg.backend.restaurant.adapters.in;

import be.kdg.backend.restaurant.adapters.in.request.CreateDraftDishRequest;
import be.kdg.backend.restaurant.adapters.in.response.DraftDishDto;
import be.kdg.backend.restaurant.domain.dish.DraftDish;
import be.kdg.backend.restaurant.domain.dish.DraftDishId;
import be.kdg.backend.restaurant.ports.in.dish.CreateDraftDishCommand;
import be.kdg.backend.restaurant.ports.in.dish.CreateDraftDishUseCase;
import be.kdg.backend.restaurant.ports.in.dish.EditDraftDishCommand;
import be.kdg.backend.restaurant.ports.in.dish.EditDishDraftUseCase;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
public class DraftDishController {

    private final EditDishDraftUseCase editDraftDishUseCase;
    private final CreateDraftDishUseCase createDraftDishUseCase;

    public DraftDishController(EditDishDraftUseCase editDraftDishUseCase, CreateDraftDishUseCase createDraftDishUseCase) {
        this.editDraftDishUseCase = editDraftDishUseCase;
        this.createDraftDishUseCase = createDraftDishUseCase;
    }


    // TODO : create a new unreleased draft and a draft from a released dish
    @PostMapping("/create-draft-dish")
    public ResponseEntity<DraftDishDto> createDraftDish(@RequestBody CreateDraftDishRequest request) {
        CreateDraftDishCommand command = new CreateDraftDishCommand(
                request.restaurantId(),
                new DraftDish(
                        request.baseDishId(),
                        request.restaurantId(),
                        request.name(),
                        request.dishType(),
                        request.foodTags(),
                        request.description(),
                        request.price(),
                        request.imageUrl(),
                        request.dishStatusActions()
                )
        );

        DraftDish createdDraftDish = createDraftDishUseCase.createDish(command);
        DraftDishDto response = DraftDishDto.fromDomain(createdDraftDish);

        return ResponseEntity.ok(response);
    }



    @PutMapping("/drafts/{draftId}/edit-draft")
    public ResponseEntity<DraftDishDto> editReleasedDraftDish(
            @PathVariable UUID draftId,
            @RequestBody DraftDishDto dto) {

        EditDraftDishCommand command = new EditDraftDishCommand(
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


