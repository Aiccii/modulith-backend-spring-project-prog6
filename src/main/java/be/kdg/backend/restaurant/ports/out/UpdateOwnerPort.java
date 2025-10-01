package be.kdg.backend.restaurant.ports.out;

import be.kdg.backend.restaurant.domain.Owner;

public interface UpdateOwnerPort {

    Owner updateOwner(Owner owner);

}
