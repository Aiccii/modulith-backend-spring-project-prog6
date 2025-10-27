package be.kdg.backend.restaurant.adapters.in.controllers.owner;

import be.kdg.backend.restaurant.adapters.in.response.OwnerDto;
import be.kdg.backend.restaurant.domain.owner.Owner;
import be.kdg.backend.restaurant.ports.in.owner.CreateOwnerCommand;
import be.kdg.backend.restaurant.ports.in.owner.CreateOwnerUseCase;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OwnerCommandController {

    private final CreateOwnerUseCase createOwnerUseCase;


    public OwnerCommandController(CreateOwnerUseCase createOwnerUseCase) {
        this.createOwnerUseCase = createOwnerUseCase;
    }


    @PostMapping("/create-owner")
    @PreAuthorize("permitAll()")
    public ResponseEntity<OwnerDto> createOwner(@RequestBody OwnerDto ownerDto) {

        CreateOwnerCommand command = new CreateOwnerCommand(new Owner(
                ownerDto.firstName(),
                ownerDto.lastName(),
                ownerDto.email(),
                ownerDto.password()
        ));

        Owner createdOwner = createOwnerUseCase.createOwner(command);

        OwnerDto response = OwnerDto.fromDomain(createdOwner);
        return ResponseEntity.ok(response);

    }

}
