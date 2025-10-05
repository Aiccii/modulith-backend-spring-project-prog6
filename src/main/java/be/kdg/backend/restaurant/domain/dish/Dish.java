package be.kdg.backend.restaurant.domain.dish;

public class Dish {

    private DishId dishId;
    private String name;
    private DishType dishType;
    private FoodTags foodTags;
    private String description;
    private float price;
    private String imageUrl;
    private DishVisibility dishVisibility;


    public Dish(DishId dishId, String name, DishType dishType, FoodTags foodTags, String description, float price, String imageUrl, DishVisibility dishVisibility) {
        this.dishId = dishId;
        this.name = name;
        this.dishType = dishType;
        this.foodTags = foodTags;
        this.description = description;
        this.price = price;
        this.imageUrl = imageUrl;
        this.dishVisibility = dishVisibility;
    }


    public Dish(String name, DishType dishType, FoodTags foodTags, String description, float price, String imageUrl, DishVisibility dishVisibility) {
        this.name = name;
        this.dishType = dishType;
        this.foodTags = foodTags;
        this.description = description;
        this.price = price;
        this.imageUrl = imageUrl;
        this.dishVisibility = dishVisibility;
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

    public FoodTags getFoodTags() {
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
}
