package be.kdg.backend.restaurant.ports.in.dish;

import be.kdg.backend.restaurant.domain.dish.DishId;
import be.kdg.backend.restaurant.domain.dish.DishStatusActions;
import be.kdg.backend.restaurant.domain.restaurant.RestaurantId;

import java.time.LocalDateTime;

public record ScheduleVisibilityChangeCommand(
        RestaurantId restaurantId,
        DishId dishId,
        DishStatusActions action,
        LocalDateTime scheduledDate
) {
}
