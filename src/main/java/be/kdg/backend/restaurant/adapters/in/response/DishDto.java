package be.kdg.backend.restaurant.adapters.in.response;

import be.kdg.backend.restaurant.domain.dish.DishType;
import be.kdg.backend.restaurant.domain.dish.DishVisibility;
import be.kdg.backend.restaurant.domain.dish.FoodTags;

import java.util.Set;
import java.util.UUID;

public record DishDto(
        String id,
        String name,
        DishType dishType,
        Set<FoodTags> foodTags,
        String description,
        float price,
        String imageUrl,
        DishVisibility dishVisibility
) {

    public static DishDto fromDomain(be.kdg.backend.restaurant.domain.dish.Dish dish) {
        return new DishDto(
                dish.getDishId().uuid().toString(),
                dish.getName(),
                dish.getDishType(),
                dish.getFoodTags(),
                dish.getDescription(),
                dish.getPrice(),
                dish.getImageUrl(),
                dish.getDishVisibility()
        );

    }
}
