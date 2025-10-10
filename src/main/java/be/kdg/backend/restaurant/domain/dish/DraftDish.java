package be.kdg.backend.restaurant.domain.dish;

import be.kdg.backend.restaurant.domain.restaurant.RestaurantId;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class DraftDish {

    private DraftDishId id;
    private DishId baseDishId; // null if it’s a brand new dish not yet published
    private RestaurantId restaurantId;
    private String name;
    private DishType dishType;
    private FoodTags foodTags;
    private String description;
    private float price;
    private String imageUrl;
    private DishVisibility dishVisibility;
    private LocalDateTime createdAt;
    private LocalDateTime scheduledPublishAt;

}
