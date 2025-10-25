package be.kdg.backend.restaurant.adapters.in.request;

import be.kdg.backend.restaurant.domain.dish.DishStatusActions;

import java.time.LocalDateTime;
import java.util.UUID;

public record ScheduleVisibilityChangeRequest(
        UUID restaurantId,
        UUID dishId,
        DishStatusActions action,
        LocalDateTime scheduledDate
) {
}
