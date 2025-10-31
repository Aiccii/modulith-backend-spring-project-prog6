package be.kdg.backend.restaurant.adapters.in.request;

import be.kdg.backend.restaurant.domain.dish.*;
import be.kdg.backend.restaurant.domain.restaurant.RestaurantId;

import java.util.Set;

public record CreateDraftDishRequest(
        DishId baseDishId,
        RestaurantId restaurantId,
        String name,
        DishType dishType,
        Set<FoodTags> foodTags,
        String description,
        float price,
        String imageUrl,
        DishStatusActions dishStatusActions
) {
}
