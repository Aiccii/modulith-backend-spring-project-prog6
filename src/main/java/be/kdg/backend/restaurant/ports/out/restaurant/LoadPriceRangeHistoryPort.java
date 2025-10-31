package be.kdg.backend.restaurant.ports.out.restaurant;

import be.kdg.backend.restaurant.domain.restaurant.PriceRangeHistoryEvent;

import java.util.List;
import java.util.UUID;

public interface LoadPriceRangeHistoryPort {
    List<PriceRangeHistoryEvent> loadHistoryForRestaurant(UUID restaurantId);
    List<PriceRangeHistoryEvent> loadAllHistory();
}
