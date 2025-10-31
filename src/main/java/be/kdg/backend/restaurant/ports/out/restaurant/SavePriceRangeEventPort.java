package be.kdg.backend.restaurant.ports.out.restaurant;

import be.kdg.backend.restaurant.domain.restaurant.PriceRangeHistoryEvent;

public interface SavePriceRangeEventPort {
    void savePriceRangeEvent(PriceRangeHistoryEvent event);
}
