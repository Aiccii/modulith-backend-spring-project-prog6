package be.kdg.backend.restaurant.ports.out.owner;

import be.kdg.backend.restaurant.domain.owner.Owner;

public interface CreateOwnerPort {
    Owner create(Owner owner);
}
