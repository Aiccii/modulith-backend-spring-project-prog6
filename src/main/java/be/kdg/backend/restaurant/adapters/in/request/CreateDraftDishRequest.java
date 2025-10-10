package be.kdg.backend.restaurant.adapters.in.request;

import be.kdg.backend.restaurant.domain.dish.*;
import be.kdg.backend.restaurant.domain.restaurant.RestaurantId;

public record CreateDraftDishRequest(
        DishId baseDishId,
        RestaurantId restaurantId,
                                     String name,
                                     DishType dishType,
                                     FoodTags foodTags,
                                     String description,
                                     float price,
                                     String imageUrl
) {
}
