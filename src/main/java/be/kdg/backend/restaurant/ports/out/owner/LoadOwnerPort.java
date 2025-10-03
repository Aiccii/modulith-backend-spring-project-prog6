package be.kdg.backend.restaurant.ports.out.owner;

import be.kdg.backend.restaurant.domain.owner.Owner;
import be.kdg.backend.restaurant.domain.owner.OwnerId;

import java.util.List;
import java.util.Optional;

public interface LoadOwnerPort {

    Optional<Owner> loadById(OwnerId id);
    List<Owner> loadAll();

}
