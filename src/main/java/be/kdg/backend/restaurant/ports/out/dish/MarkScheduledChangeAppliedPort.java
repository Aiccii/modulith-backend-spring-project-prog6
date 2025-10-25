package be.kdg.backend.restaurant.ports.out.dish;

import be.kdg.backend.restaurant.domain.dish.VisibilityDateChanger;

public interface MarkScheduledChangeAppliedPort {

    /**
     * Mark a scheduled change as applied
     */
    void markApplied(VisibilityDateChanger change);
}
