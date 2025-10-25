package be.kdg.backend.restaurant.core.dish;

import be.kdg.backend.restaurant.domain.dish.VisibilityDateChanger;
import be.kdg.backend.restaurant.ports.in.dish.ScheduleVisibilityChangeCommand;
import be.kdg.backend.restaurant.ports.in.dish.ScheduleVisibilityChangeUseCase;
import be.kdg.backend.restaurant.ports.out.dish.LoadDishPort;
import be.kdg.backend.restaurant.ports.out.dish.SaveScheduledChangePort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class ScheduleVisibilityChangeUseCaseImpl implements ScheduleVisibilityChangeUseCase {

    private static final Logger log = LoggerFactory.getLogger(ScheduleVisibilityChangeUseCaseImpl.class);

    private final SaveScheduledChangePort saveScheduledChangePort;
    private final LoadDishPort loadDishPort;

    public ScheduleVisibilityChangeUseCaseImpl(SaveScheduledChangePort saveScheduledChangePort, LoadDishPort loadDishPort) {
        this.saveScheduledChangePort = saveScheduledChangePort;
        this.loadDishPort = loadDishPort;
    }

    @Override
    @Transactional
    public VisibilityDateChanger scheduleChange(ScheduleVisibilityChangeCommand command) {
        log.info("Scheduling visibility change for dish {} at {}", command.dishId(), command.scheduledDate());

        // Validate dish exists
        loadDishPort.loadById(command.dishId())
                .orElseThrow(() -> new IllegalArgumentException("Dish not found: " + command.dishId()));

        // Validate scheduled date is in the future
        if (command.scheduledDate().isBefore(LocalDateTime.now())) {
            throw new IllegalArgumentException("Scheduled date must be in the future");
        }

        // Create and persist the scheduled change
        VisibilityDateChanger change = new VisibilityDateChanger(
                command.scheduledDate(),
                command.restaurantId(),
                command.dishId(),
                command.action()
        );

        VisibilityDateChanger saved = saveScheduledChangePort.save(change);

        log.info("Successfully scheduled visibility change with id {}", saved.getId());

        return saved;
    }
}
