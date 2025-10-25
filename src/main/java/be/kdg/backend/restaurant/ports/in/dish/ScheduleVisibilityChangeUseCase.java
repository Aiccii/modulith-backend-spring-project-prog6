package be.kdg.backend.restaurant.ports.in.dish;

import be.kdg.backend.restaurant.domain.dish.VisibilityDateChanger;

public interface ScheduleVisibilityChangeUseCase {

    /**
     * Schedule a visibility change for a dish at a specific date/time
     */
    VisibilityDateChanger scheduleChange(ScheduleVisibilityChangeCommand command);
}
