package be.kdg.backend.restaurant.adapters.in.controllers.owner;

import be.kdg.backend.common.security.KeycloakService;
import be.kdg.backend.restaurant.adapters.in.request.CreateOwnerRequest;
import be.kdg.backend.restaurant.adapters.in.response.OwnerDto;
import be.kdg.backend.restaurant.domain.owner.Owner;
import be.kdg.backend.restaurant.domain.owner.OwnerId;
import be.kdg.backend.restaurant.ports.in.owner.CreateOwnerCommand;
import be.kdg.backend.restaurant.ports.in.owner.CreateOwnerUseCase;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.HttpClientErrorException;

import java.util.Map;
import java.util.UUID;

@RestController
public class OwnerCommandController {

    private final CreateOwnerUseCase createOwnerUseCase;
    private final KeycloakService keycloakService;

    public OwnerCommandController(CreateOwnerUseCase createOwnerUseCase, KeycloakService keycloakService) {
        this.createOwnerUseCase = createOwnerUseCase;
        this.keycloakService = keycloakService;
    }

    // the ? bcs we return 2 different stuff based on outcome
    @PostMapping("/create-owner")
    public ResponseEntity<?> createOwner(@RequestBody CreateOwnerRequest request,
                                         Authentication authentication) {
        try {
            // Extract ownerId from JWT token (Keycloak user 'sub' claim)
            Jwt jwt = (Jwt) authentication.getPrincipal();
            String ownerId = jwt.getSubject();

            // Create Owner entity in database with the Keycloak user ID
            Owner owner = new Owner(
                    OwnerId.of(UUID.fromString(ownerId)),
                    request.firstName(),
                    request.lastName(),
                    request.email(),
                    request.password()
            );

            CreateOwnerCommand command = new CreateOwnerCommand(owner);
            Owner createdOwner = createOwnerUseCase.createOwner(command);

            OwnerDto response = OwnerDto.fromDomain(createdOwner);
            return ResponseEntity.ok(response);

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "Owner registration failed: " + e.getMessage()));
        }
    }


}
