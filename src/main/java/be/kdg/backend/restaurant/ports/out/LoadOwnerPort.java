package be.kdg.backend.restaurant.ports.out;

import be.kdg.backend.restaurant.domain.Owner;
import be.kdg.backend.restaurant.domain.OwnerId;

import java.util.List;
import java.util.Optional;

public interface LoadOwnerPort {

    Optional<Owner> loadById(OwnerId id);
    List<Owner> loadAll();

}
