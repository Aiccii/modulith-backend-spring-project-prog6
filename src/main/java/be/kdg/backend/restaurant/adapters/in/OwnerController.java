package be.kdg.backend.restaurant.adapters.in;

import be.kdg.backend.restaurant.adapters.in.response.OwnerDto;
import be.kdg.backend.restaurant.adapters.in.response.RestaurantDto;
import be.kdg.backend.restaurant.domain.owner.Owner;
import be.kdg.backend.restaurant.domain.restaurant.Restaurant;
import be.kdg.backend.restaurant.ports.in.owner.CreateOwnerCommand;
import be.kdg.backend.restaurant.ports.in.owner.CreateOwnerUseCase;
import be.kdg.backend.restaurant.ports.in.restaurant.CreateRestaurantCommand;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OwnerController {


    private final CreateOwnerUseCase createOwnerUseCase;


    public OwnerController(CreateOwnerUseCase createOwnerUseCase) {
        this.createOwnerUseCase = createOwnerUseCase;
    }

    @PostMapping("/create-owner")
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
