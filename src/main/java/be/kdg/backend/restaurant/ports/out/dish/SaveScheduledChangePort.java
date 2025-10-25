package be.kdg.backend.restaurant.ports.out.dish;

import be.kdg.backend.restaurant.domain.dish.VisibilityDateChanger;

public interface SaveScheduledChangePort {

    /**
     * Save a scheduled visibility change
     */
    VisibilityDateChanger save(VisibilityDateChanger change);
}
