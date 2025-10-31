package be.kdg.backend.restaurant.adapters.in.response;

import be.kdg.backend.restaurant.domain.owner.Owner;
import be.kdg.backend.restaurant.domain.restaurant.Restaurant;

public record OwnerDto(
         String id,
         String firstName,
         String lastName,
         String email,
         String password
) {
    public static OwnerDto fromDomain(Owner createdOwner) {
        return new OwnerDto(
                createdOwner.getId().uuid().toString(),
                createdOwner.getFirstName(),
                createdOwner.getLastName(),
                createdOwner.getEmail(),
                createdOwner.getPassword()
        );
    }
}

