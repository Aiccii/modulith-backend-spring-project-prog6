package be.kdg.backend.restaurant.ports.in.owner;

import be.kdg.backend.restaurant.domain.owner.Owner;

public interface CreateOwnerUseCase {

    Owner createOwner(CreateOwnerCommand command);

}
