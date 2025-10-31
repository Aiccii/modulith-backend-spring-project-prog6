package be.kdg.backend.restaurant.adapters.out.restaurant;

import be.kdg.backend.restaurant.domain.restaurant.PriceRangeHistoryEvent;
import be.kdg.backend.restaurant.ports.out.restaurant.LoadPriceRangeHistoryPort;
import be.kdg.backend.restaurant.ports.out.restaurant.SavePriceRangeEventPort;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Component
public class PriceRangeEventStoreAdapter implements SavePriceRangeEventPort, LoadPriceRangeHistoryPort {

    private final RestaurantPriceRangeEventStoreRepository repository;

    public PriceRangeEventStoreAdapter(RestaurantPriceRangeEventStoreRepository repository) {
        this.repository = repository;
    }

    @Override
    public void savePriceRangeEvent(PriceRangeHistoryEvent event) {
        RestaurantPriceRangeEventStoreJpaEntity entity = new RestaurantPriceRangeEventStoreJpaEntity(
                event.eventId(),
                event.restaurantId(),
                event.eventType(),
                event.oldPriceRange(),
                event.newPriceRange(),
                event.averageDishPrice(),
                event.occurredAt(),
                event.reason()
        );
        repository.save(entity);
    }

    @Override
    public List<PriceRangeHistoryEvent> loadHistoryForRestaurant(UUID restaurantId) {
        return repository.findByRestaurantIdOrderByOccurredAtAsc(restaurantId)
                .stream()
                .map(this::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<PriceRangeHistoryEvent> loadAllHistory() {
        return repository.findAllByOrderByOccurredAtAsc()
                .stream()
                .map(this::toDomain)
                .collect(Collectors.toList());
    }

    private PriceRangeHistoryEvent toDomain(RestaurantPriceRangeEventStoreJpaEntity entity) {
        return new PriceRangeHistoryEvent(
                entity.getEventId(),
                entity.getRestaurantId(),
                entity.getEventType(),
                entity.getOldPriceRange(),
                entity.getNewPriceRange(),
                entity.getAverageDishPrice(),
                entity.getOccurredAt(),
                entity.getReason()
        );
    }
}
