package be.kdg.backend.restaurant.core.owner;

import be.kdg.backend.restaurant.domain.owner.Owner;
import be.kdg.backend.restaurant.domain.owner.OwnerId;
import be.kdg.backend.restaurant.domain.restaurant.Restaurant;
import be.kdg.backend.restaurant.domain.restaurant.RestaurantId;
import be.kdg.backend.restaurant.ports.in.owner.CreateOwnerCommand;
import be.kdg.backend.restaurant.ports.in.owner.CreateOwnerUseCase;
import be.kdg.backend.restaurant.ports.in.restaurant.CreateRestaurantCommand;
import be.kdg.backend.restaurant.ports.out.owner.CreateOwnerPort;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
public class CreateOwnerUseCaseImpl implements CreateOwnerUseCase {


    private final CreateOwnerPort createOwnerPort;

    public CreateOwnerUseCaseImpl(CreateOwnerPort createOwnerPort) {
        this.createOwnerPort = createOwnerPort;
    }

    /**
     * @return creates a new owner
     */
    @Override
    public Owner createOwner(CreateOwnerCommand command) {
        log.info("Create owner command: {}", command);

        Owner owner = new Owner(
                OwnerId.create(),
                command.owner().getFirstName(),
                command.owner().getLastName(),
                command.owner().getEmail(),
                command.owner().getPassword()
        );

        return this.createOwnerPort.create(owner);
    }
}

