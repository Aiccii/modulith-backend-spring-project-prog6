package be.kdg.backend.restaurant.domain.dish;

import be.kdg.backend.restaurant.domain.restaurant.RestaurantId;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.Set;

@Getter
@Setter
public class DraftDish {

    private DraftDishId id;
    private DishId baseDishId; // null if it's a brand new dish not yet published
    private RestaurantId restaurantId;
    private String name;
    private DishType dishType;
    private Set<FoodTags> foodTags;
    private String description;
    private float price;
    private String imageUrl;
    private DishVisibility dishVisibility;
    private LocalDateTime createdAt;
    private LocalDateTime scheduledPublishAt;
    private DishStatusActions dishStatusActions;
    private boolean published = false;

    public DraftDish(DraftDishId id, DishId baseDishId, RestaurantId restaurantId, String name, DishType dishType, Set<FoodTags> foodTags, String description, float price, String imageUrl, DishVisibility dishVisibility, LocalDateTime createdAt, LocalDateTime scheduledPublishAt) {
        this.id = id;
        this.baseDishId = baseDishId;
        this.restaurantId = restaurantId;
        this.name = name;
        this.dishType = dishType;
        this.foodTags = foodTags;
        this.description = description;
        this.price = price;
        this.imageUrl = imageUrl;
        this.dishVisibility = dishVisibility;
        this.createdAt = createdAt;
        this.scheduledPublishAt = scheduledPublishAt;
    }




    public DraftDish(DraftDishId id, RestaurantId restaurantId, String name, DishType dishType, Set<FoodTags> foodTags, String description, float price, String imageUrl, DishVisibility dishVisibility, LocalDateTime createdAt, LocalDateTime scheduledPublishAt) {
        this.id = id;
        this.restaurantId = restaurantId;
        this.name = name;
        this.dishType = dishType;
        this.foodTags = foodTags;
        this.description = description;
        this.price = price;
        this.imageUrl = imageUrl;
        this.dishVisibility = dishVisibility;
        this.createdAt = createdAt;
        this.scheduledPublishAt = scheduledPublishAt;
    }

    public DraftDish(DishId baseDishId, RestaurantId restaurantId, String name, DishType dishType, Set<FoodTags> foodTags, String description, float price, String imageUrl, DishVisibility dishVisibility, LocalDateTime createdAt, LocalDateTime scheduledPublishAt) {
        this.baseDishId = baseDishId;
        this.restaurantId = restaurantId;
        this.name = name;
        this.dishType = dishType;
        this.foodTags = foodTags;
        this.description = description;
        this.price = price;
        this.imageUrl = imageUrl;
        this.dishVisibility = dishVisibility;
        this.createdAt = createdAt;
        this.scheduledPublishAt = scheduledPublishAt;
    }

    public DraftDish(DraftDishId draftDishId, DishId dishId, RestaurantId restaurantId, String name, DishType dishType, Set<FoodTags> foodTags, String description, float price, String imageUrl, DishVisibility dishVisibility ) {
        this.id = draftDishId;
        this.baseDishId = dishId;
        this.restaurantId = restaurantId;
        this.name = name;
        this.dishType = dishType;
        this.foodTags = foodTags;
        this.description = description;
        this.price = price;
        this.imageUrl = imageUrl;
        this.dishVisibility = dishVisibility;
    }


    public DraftDish(DraftDishId draftDishId, RestaurantId restaurantId, String name, DishType dishType, Set<FoodTags> foodTags, String description, float price, String imageUrl, DishVisibility dishVisibility, DishStatusActions dishStatusActions) {
        this.id = draftDishId;
        this.restaurantId = restaurantId;
        this.name = name;
        this.dishType = dishType;
        this.foodTags = foodTags;
        this.description = description;
        this.price = price;
        this.imageUrl = imageUrl;
        this.dishVisibility = dishVisibility;
        this.dishStatusActions = dishStatusActions;
    }


    public DraftDish(RestaurantId restaurantId, String name, DishType dishType, Set<FoodTags> foodTags, String description, float price, String imageUrl) {
        this.restaurantId = restaurantId;
        this.name = name;
        this.dishType = dishType;
        this.foodTags = foodTags;
        this.description = description;
        this.price = price;
        this.imageUrl = imageUrl;
        this.dishVisibility = DishVisibility.DRAFT;
        this.createdAt = LocalDateTime.now();
    }

    public DraftDish(DishId baseDishId, RestaurantId restaurantId, String name, DishType dishType, Set<FoodTags> foodTags, String description, float price, String imageUrl) {
        this.baseDishId = baseDishId;
        this.restaurantId = restaurantId;
        this.name = name;
        this.dishType = dishType;
        this.foodTags = foodTags;
        this.description = description;
        this.price = price;
        this.imageUrl = imageUrl;
        this.dishVisibility = DishVisibility.DRAFT;
        this.createdAt = LocalDateTime.now();
    }

    public DraftDish(DraftDishId id, RestaurantId restaurantId, String name, DishType dishType, Set<FoodTags> foodTags, String description, float price, String imageUrl) {
        this.id = id;
        this.restaurantId = restaurantId;
        this.name = name;
        this.dishType = dishType;
        this.foodTags = foodTags;
        this.description = description;
        this.price = price;
        this.imageUrl = imageUrl;
        this.dishVisibility = DishVisibility.DRAFT;
        this.createdAt = LocalDateTime.now();
    }

    public DraftDish(DishId dishId, RestaurantId restaurantId, String name, DishType dishType, Set<FoodTags> foodTags, String description, float price, String imageUrl, DishStatusActions dishStatusActions) {
        this.baseDishId = dishId;
        this.restaurantId = restaurantId;
        this.name = name;
        this.dishType = dishType;
        this.foodTags = foodTags;
        this.description = description;
        this.price = price;
        this.imageUrl = imageUrl;
        this.dishVisibility = DishVisibility.DRAFT;
        this.createdAt = LocalDateTime.now();
        this.dishStatusActions = dishStatusActions;
    }

    public DraftDish(DraftDishId draftDishId, DishId dishId, RestaurantId restaurantId, String name, DishType dishType, Set<FoodTags> foodTags, String description, float price, String imageUrl, DishVisibility dishVisibility, DishStatusActions dishStatusActions) {
        this.id = draftDishId;
        this.baseDishId = dishId;
        this.restaurantId = restaurantId;
        this.name = name;
        this.dishType = dishType;
        this.foodTags = foodTags;
        this.description = description;
        this.price = price;
        this.imageUrl = imageUrl;
        this.dishVisibility = dishVisibility;
        this.dishStatusActions = dishStatusActions;
    }


    public void markAsPublished() {
        this.published = true;
    }



}
