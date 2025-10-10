package be.kdg.backend.restaurant.adapters.in.request;

import be.kdg.backend.restaurant.domain.dish.DishType;
import be.kdg.backend.restaurant.domain.dish.DishVisibility;
import be.kdg.backend.restaurant.domain.dish.FoodTags;
import be.kdg.backend.restaurant.domain.restaurant.RestaurantId;

public record CreateDishRequest(RestaurantId restaurantId,
                                String name,
                                DishType dishType,
                                FoodTags foodTags,
                                String description,
                                float price,
                                String imageUrl,
                                DishVisibility dishVisibility) {
}
