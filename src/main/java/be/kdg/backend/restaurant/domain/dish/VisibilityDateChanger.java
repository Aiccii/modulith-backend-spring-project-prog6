package be.kdg.backend.restaurant.domain.dish;

import be.kdg.backend.restaurant.domain.restaurant.RestaurantId;

import java.time.LocalDateTime;

public class VisibilityDateChanger {
    private final LocalDateTime date;
    private final RestaurantId restaurantId;
    private final DishId dishId;
    private final DishStatusActions dishStatusActions;

    public VisibilityDateChanger(LocalDateTime date, RestaurantId restaurantId, DishId dishId, DishStatusActions dishStatusActions) {
        this.date = date;
        this.restaurantId = restaurantId;
        this.dishId = dishId;
        this.dishStatusActions = dishStatusActions;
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
