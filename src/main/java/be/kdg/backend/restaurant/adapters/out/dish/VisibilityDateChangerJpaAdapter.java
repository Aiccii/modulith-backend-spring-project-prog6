package be.kdg.backend.restaurant.adapters.out.dish;

import be.kdg.backend.restaurant.domain.dish.DishId;
import be.kdg.backend.restaurant.domain.dish.VisibilityDateChanger;
import be.kdg.backend.restaurant.domain.restaurant.RestaurantId;
import be.kdg.backend.restaurant.ports.out.dish.LoadScheduledChangesPort;
import be.kdg.backend.restaurant.ports.out.dish.MarkScheduledChangeAppliedPort;
import be.kdg.backend.restaurant.ports.out.dish.SaveScheduledChangePort;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

@Component
public class VisibilityDateChangerJpaAdapter implements SaveScheduledChangePort, LoadScheduledChangesPort, MarkScheduledChangeAppliedPort {

    private final VisibilityDateChangerJpaRepository repository;

    public VisibilityDateChangerJpaAdapter(VisibilityDateChangerJpaRepository repository) {
        this.repository = repository;
    }

    @Override
    public VisibilityDateChanger save(VisibilityDateChanger change) {
        VisibilityDateChangerJpaEntity entity = new VisibilityDateChangerJpaEntity(
                change.getDate(),
                change.getRestaurantId().uuid(),
                change.getDishId().uuid(),
                change.getDishStatusActions()
        );

        VisibilityDateChangerJpaEntity saved = repository.save(entity);

        return new VisibilityDateChanger(
                saved.getId(),
                saved.getScheduledDate(),
                new RestaurantId(saved.getRestaurantId()),
                new DishId(saved.getDishId()),
                saved.getAction()
        );
    }

    @Override
    public List<VisibilityDateChanger> findDueChanges(LocalDateTime now) {
        return repository.findByScheduledDateBeforeAndAppliedFalse(now).stream()
                .map(this::toDomain)
                .toList();
    }

    @Override
    public List<VisibilityDateChanger> findByDish(DishId dishId) {
        return repository.findByDishIdAndAppliedFalse(dishId.uuid()).stream()
                .map(this::toDomain)
                .toList();
    }

    @Override
    public void markApplied(VisibilityDateChanger change) {
        repository.findById(change.getId())
                .ifPresent(entity -> {
                    entity.setApplied(true);
                    repository.save(entity);
                });
    }

    private VisibilityDateChanger toDomain(VisibilityDateChangerJpaEntity entity) {
        return new VisibilityDateChanger(
                entity.getId(),
                entity.getScheduledDate(),
                new RestaurantId(entity.getRestaurantId()),
                new DishId(entity.getDishId()),
                entity.getAction()
        );
    }
}
