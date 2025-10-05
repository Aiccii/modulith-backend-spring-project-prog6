package be.kdg.backend.restaurant.domain.restaurant;

import be.kdg.backend.common.events.DomainEvent;
import be.kdg.backend.common.events.PriceRangeDecreaseEvent;
import be.kdg.backend.common.events.PriceRangeIncreaseEvent;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class RestaurantEventWindow {

    private final PriceRange priceRange;
    private final LocalDateTime priceRangeDate;
    private final List<DomainEvent> windowEvents = new ArrayList<>();

    public RestaurantEventWindow(PriceRange priceRange, LocalDateTime priceRangeDate) {
        this.priceRange = priceRange;
        this.priceRangeDate = priceRangeDate;
    }


    public RestaurantEventWindow(PriceRange priceRange, LocalDateTime priceRangeDate, List<DomainEvent> windowEvents) {
        this.priceRange = priceRange;
        this.priceRangeDate = priceRangeDate;
        this.windowEvents.addAll(windowEvents);
    }


    public PriceRange getCurrentPriceRange() {
        PriceRange currentRange = this.priceRange;

        for (DomainEvent event : windowEvents) {
            if (event instanceof PriceRangeIncreaseEvent increaseEvent) {
                currentRange = increaseEvent.priceRange();
            } else if (event instanceof PriceRangeDecreaseEvent decreaseEvent) {
                currentRange = decreaseEvent.priceRange();
            }
        }

        return currentRange;
    }




    public void addEvent(DomainEvent event) {
        windowEvents.add(event);
    }

    public List<DomainEvent> getWindowEvents() {
        return new ArrayList<>(windowEvents);
    }

    public PriceRange getPriceRange() {
        return priceRange;
    }

    public LocalDateTime getPriceRangeDate() {
        return priceRangeDate;
    }



}
