package be.kdg.backend.restaurant.adapters.out.dish;

import be.kdg.backend.restaurant.domain.dish.DishType;
import be.kdg.backend.restaurant.domain.dish.DishVisibility;
import be.kdg.backend.restaurant.domain.dish.FoodTags;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Entity
@Getter
@Setter
@Table(name = "dish", schema = "kdg_restaurants")
public class DishJpaEntity {

    @Id
    private UUID id;
    private String name;
    @Enumerated(EnumType.STRING)
    private DishType dishType;
    @Enumerated(EnumType.STRING)
    private FoodTags foodTags;
    private String description;
    private float price;
    private String imageUrl;
    @Enumerated(EnumType.STRING)
    private DishVisibility dishVisibility;
    private UUID restaurantId;


    public DishJpaEntity() {
    }


    public DishJpaEntity(UUID id, String name, DishType dishType, FoodTags foodTags, String description, float price, String imageUrl, DishVisibility dishVisibility, UUID restaurantId) {
        this.id = id;
        this.name = name;
        this.dishType = dishType;
        this.foodTags = foodTags;
        this.description = description;
        this.price = price;
        this.imageUrl = imageUrl;
        this.dishVisibility = dishVisibility;
        this.restaurantId = restaurantId;
    }

    public DishJpaEntity(String name, DishType dishType, FoodTags foodTags, String description, float price, String imageUrl, DishVisibility dishVisibility, UUID restaurantId) {
        this.name = name;
        this.dishType = dishType;
        this.foodTags = foodTags;
        this.description = description;
        this.price = price;
        this.imageUrl = imageUrl;
        this.dishVisibility = dishVisibility;
        this.restaurantId = restaurantId;
    }
}
