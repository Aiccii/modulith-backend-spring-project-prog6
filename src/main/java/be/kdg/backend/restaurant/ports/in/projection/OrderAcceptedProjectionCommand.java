package be.kdg.backend.restaurant.ports.in.projection;

import java.util.UUID;

public record OrderAcceptedProjectionCommand(UUID restaurantId) {
}
