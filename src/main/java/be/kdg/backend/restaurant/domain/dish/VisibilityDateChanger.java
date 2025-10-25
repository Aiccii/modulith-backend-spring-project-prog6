package be.kdg.backend.restaurant.domain.dish;

import be.kdg.backend.restaurant.domain.restaurant.RestaurantId;

import java.time.LocalDateTime;
import java.util.UUID;

public class VisibilityDateChanger {
    private final UUID id;
    private final LocalDateTime date;
    private final RestaurantId restaurantId;
    private final DishId dishId;
    private final DishStatusActions dishStatusActions;

    public VisibilityDateChanger(LocalDateTime date, RestaurantId restaurantId, DishId dishId, DishStatusActions dishStatusActions) {
        this.id = null; // Will be assigned by persistence layer
        this.date = date;
        this.restaurantId = restaurantId;
        this.dishId = dishId;
        this.dishStatusActions = dishStatusActions;
    }

    public VisibilityDateChanger(UUID id, LocalDateTime date, RestaurantId restaurantId, DishId dishId, DishStatusActions dishStatusActions) {
        this.id = id;
        this.date = date;
        this.restaurantId = restaurantId;
        this.dishId = dishId;
        this.dishStatusActions = dishStatusActions;
    }

    public UUID getId() {
        return id;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public RestaurantId getRestaurantId() {
        return restaurantId;
    }

    public DishId getDishId() {
        return dishId;
    }

    public DishStatusActions getDishStatusActions() {
        return dishStatusActions;
    }
}
