package be.kdg.backend.restaurant.adapters.in;

import be.kdg.backend.restaurant.domain.dish.DishStatusActions;
import be.kdg.backend.restaurant.domain.dish.VisibilityDateChanger;
import be.kdg.backend.restaurant.ports.in.dish.PublishDishCommand;
import be.kdg.backend.restaurant.ports.in.dish.PublishDishUseCase;
import be.kdg.backend.restaurant.ports.in.dish.UnPublishDishCommand;
import be.kdg.backend.restaurant.ports.in.dish.UnPublishDishUseCase;
import be.kdg.backend.restaurant.ports.out.dish.LoadScheduledChangesPort;
import be.kdg.backend.restaurant.ports.out.dish.MarkScheduledChangeAppliedPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;


@Component
public class ScheduledDishStatusChange {

    private static final Logger log = LoggerFactory.getLogger(ScheduledDishStatusChange.class);

    private final UnPublishDishUseCase unPublishDishUseCase;
    private final PublishDishUseCase publishDishUseCase;
    private final LoadScheduledChangesPort loadScheduledChangesPort;
    private final MarkScheduledChangeAppliedPort markScheduledChangeAppliedPort;

    public ScheduledDishStatusChange(
            UnPublishDishUseCase unPublishDishUseCase,
            PublishDishUseCase publishDishUseCase,
            LoadScheduledChangesPort loadScheduledChangesPort,
            MarkScheduledChangeAppliedPort markScheduledChangeAppliedPort) {
        this.unPublishDishUseCase = unPublishDishUseCase;
        this.publishDishUseCase = publishDishUseCase;
        this.loadScheduledChangesPort = loadScheduledChangesPort;
        this.markScheduledChangeAppliedPort = markScheduledChangeAppliedPort;
    }

    /**
     * runs every 30s
     */
    @Scheduled(fixedRate = 30_000, initialDelay = 10_000)
    @Transactional
    public void applyDueVisibilityChanges() {
        log.debug("Checking for due visibility changes...");

        List<VisibilityDateChanger> dueChanges = loadScheduledChangesPort.findDueChanges(LocalDateTime.now());

        if (dueChanges.isEmpty()) {
            log.debug("No due visibility changes found");
            return;
        }

        log.info("Found {} due visibility changes to apply", dueChanges.size());

        for (VisibilityDateChanger change : dueChanges) {
            try {
                applyVisibilityChange(change);
                markScheduledChangeAppliedPort.markApplied(change);
                log.info("Successfully applied visibility change {} for dish {}", change.getId(), change.getDishId());
            } catch (Exception e) {
                log.error("Failed to apply visibility change {} for dish {}: {}",
                        change.getId(), change.getDishId(), e.getMessage(), e);
                // Continue with next change even if one fails
            }
        }
    }

    private void applyVisibilityChange(VisibilityDateChanger change) {
        switch (change.getDishStatusActions()) {
            case TO_BE_PUBLISHED -> {
                PublishDishCommand command = new PublishDishCommand(
                        change.getRestaurantId(),
                        change.getDishId()
                );
                publishDishUseCase.publishDish(command);
                log.info("Published dish {} as scheduled", change.getDishId());
            }
            case TO_BE_UNPUBLISHED -> {
                UnPublishDishCommand command = new UnPublishDishCommand(
                        change.getRestaurantId(),
                        change.getDishId()
                );
                unPublishDishUseCase.unPublishDish(command);
                log.info("Unpublished dish {} as scheduled", change.getDishId());
            }
            default -> log.warn("Unknown action {} for scheduled change {}",
                    change.getDishStatusActions(), change.getId());
        }
    }
}
