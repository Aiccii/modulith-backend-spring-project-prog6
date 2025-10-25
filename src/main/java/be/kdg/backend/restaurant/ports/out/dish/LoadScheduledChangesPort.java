package be.kdg.backend.restaurant.ports.out.dish;

import be.kdg.backend.restaurant.domain.dish.DishId;
import be.kdg.backend.restaurant.domain.dish.VisibilityDateChanger;

import java.time.LocalDateTime;
import java.util.List;

public interface LoadScheduledChangesPort {

    /**
     * Find all scheduled visibility changes that are due and not yet applied
     */
    List<VisibilityDateChanger> findDueChanges(LocalDateTime now);

    /**
     * Find all pending scheduled changes for a specific dish
     */
    List<VisibilityDateChanger> findByDish(DishId dishId);
}
