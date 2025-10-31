package be.kdg.backend.restaurant.domain.dish;

import be.kdg.backend.restaurant.domain.restaurant.RestaurantId;

import java.util.Set;

public class Dish {

    private DishId dishId;
    private String name;
    private DishType dishType;
    private Set<FoodTags> foodTags;
    private String description;
    private float price;
    private String imageUrl;
    private DishVisibility dishVisibility;
    private RestaurantId restaurantId;
    private DishStatusActions dishStatusActions;


    public Dish(DishId dishId, String name, DishType dishType, Set<FoodTags> foodTags, String description, float price, String imageUrl, DishVisibility dishVisibility, RestaurantId restaurantId) {
        this.dishId = dishId;
        this.name = name;
        this.dishType = dishType;
        this.foodTags = foodTags;
        this.description = description;
        this.price = price;
        this.imageUrl = imageUrl;
        this.dishVisibility = dishVisibility;
        this.restaurantId = restaurantId;
    }

    public Dish(DishId dishId, String name, DishType dishType, Set<FoodTags> foodTags, String description, float price, String imageUrl, DishVisibility dishVisibility) {
        this.dishId = dishId;
        this.name = name;
        this.dishType = dishType;
        this.foodTags = foodTags;
        this.description = description;
        this.price = price;
        this.imageUrl = imageUrl;
        this.dishVisibility = dishVisibility;
    }


    public Dish(String name, DishType dishType, Set<FoodTags> foodTags, String description, float price, String imageUrl, DishVisibility dishVisibility, RestaurantId restaurantId) {
        this.name = name;
        this.dishType = dishType;
        this.foodTags = foodTags;
        this.description = description;
        this.price = price;
        this.imageUrl = imageUrl;
        this.dishVisibility = dishVisibility;
        this.restaurantId = restaurantId;
    }


    public Dish(String name, DishType dishType, Set<FoodTags> foodTags, String description, float price, String imageUrl, DishVisibility dishVisibility) {
        this.name = name;
        this.dishType = dishType;
        this.foodTags = foodTags;
        this.description = description;
        this.price = price;
        this.imageUrl = imageUrl;
        this.dishVisibility = dishVisibility;
    }


    public void publish() {
        this.dishVisibility = DishVisibility.PUBLISHED;
    }

    public void unpublish() {
        this.dishVisibility = DishVisibility.UNPUBLISHED;
    }

    public void markOutOfStock() {
        this.dishVisibility = DishVisibility.OUT_OF_STOCK;
    }

//    public VisibilityDateChanger setPublishScheduled() {
//        return Schedule.nextVisibilityDateChanger(restaurantId, dishId, dishStatusActions);
//    }

    public Dish updateFromDraft(DraftDish draft) {
        this.name = draft.getName();
        this.description = draft.getDescription();
        this.price = draft.getPrice();
        this.imageUrl = draft.getImageUrl();
        this.dishType = draft.getDishType();
        this.foodTags = draft.getFoodTags();
        return this;
    }

    public static Dish fromDraft(DraftDish draft) {
        return new Dish(
                draft.getName(),
                draft.getDishType(),
                draft.getFoodTags(),
                draft.getDescription(),
                draft.getPrice(),
                draft.getImageUrl(),
                DishVisibility.PUBLISHED,
                draft.getRestaurantId()
        );
    }


    public DishId getDishId() {
        return dishId;
    }

    public String getName() {
        return name;
    }

    public DishType getDishType() {
        return dishType;
    }

    public Set<FoodTags> getFoodTags() {
        return foodTags;
    }

    public String getDescription() {
        return description;
    }

    public float getPrice() {
        return price;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public DishVisibility getDishVisibility() {
        return dishVisibility;
    }

    public RestaurantId getRestaurantId() {
        return restaurantId;
    }

    public DishStatusActions getDishStatusActions() {
        return dishStatusActions;
    }


}
