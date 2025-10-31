package be.kdg.backend.restaurant.adapters.in.controllers.owner;

import be.kdg.backend.restaurant.domain.owner.Owner;
import be.kdg.backend.restaurant.domain.owner.OwnerId;
import be.kdg.backend.restaurant.ports.out.owner.LoadOwnerPort;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;
import java.util.UUID;

@RestController
public class OwnerQueryController {

    private final LoadOwnerPort loadOwnerPort;

    public OwnerQueryController(LoadOwnerPort loadOwnerPort) {
        this.loadOwnerPort = loadOwnerPort;
    }

    @GetMapping("/owner/restaurant-id")
    public ResponseEntity<RestaurantIdResponse> getOwnerRestaurantId(@AuthenticationPrincipal Jwt jwt) {
        // Extract owner ID from JWT token
        String ownerIdFromToken = jwt.getClaimAsString("sub");
        UUID ownerId = UUID.fromString(ownerIdFromToken);

        // Load owner from database
        Optional<Owner> ownerOpt = loadOwnerPort.loadById(OwnerId.of(ownerId));

        if (ownerOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Owner owner = ownerOpt.get();

        // Return restaurant ID (null if owner has no restaurant yet)
        String restaurantId = owner.getRestaurantId() != null
            ? owner.getRestaurantId().uuid().toString()
            : null;

        return ResponseEntity.ok(new RestaurantIdResponse(restaurantId));
    }

    public record RestaurantIdResponse(String restaurantId) {}
}
