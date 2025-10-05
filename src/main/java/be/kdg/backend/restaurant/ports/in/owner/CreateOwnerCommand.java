package be.kdg.backend.restaurant.ports.in.owner;

import be.kdg.backend.restaurant.domain.owner.Owner;
import org.springframework.util.Assert;

import java.util.Objects;

public record CreateOwnerCommand(Owner owner) {

    public CreateOwnerCommand {
        Assert.notNull(owner.getFirstName(), "First name must not be null");
        Assert.notNull(owner.getLastName(), "Last name must not be null");
        Assert.notNull(owner.getEmail(), "Email must not be null");
        Assert.notNull(owner.getPassword(), "Password must not be null");
    }
}
