package be.kdg.backend.restaurant.adapters.in.response;

import be.kdg.backend.restaurant.domain.dish.*;
import be.kdg.backend.restaurant.domain.restaurant.RestaurantId;

import java.util.Set;

public record DraftDishDto(
        DishId baseDishId,
        String name,
        DishType dishType,
        Set<FoodTags> foodTags,
        String description,
        float price,
        String imageUrl,
        DishVisibility dishVisibility,
        RestaurantId restaurantId,
        boolean published,
        DishStatusActions draftDishStatusActions
) {
    public static DraftDishDto fromDomain(DraftDish draftDish) {
        return new DraftDishDto(
                draftDish.getBaseDishId(),
                draftDish.getName(),
                draftDish.getDishType(),
                draftDish.getFoodTags(),
                draftDish.getDescription(),
                draftDish.getPrice(),
                draftDish.getImageUrl(),
                draftDish.getDishVisibility(),
                draftDish.getRestaurantId(),
                draftDish.isPublished(),
                draftDish.getDishStatusActions()
        );
    }
}
