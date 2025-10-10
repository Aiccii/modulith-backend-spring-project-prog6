package be.kdg.backend.restaurant.adapters.out.draftDish;

import be.kdg.backend.restaurant.domain.dish.DishType;
import be.kdg.backend.restaurant.domain.dish.DishVisibility;
import be.kdg.backend.restaurant.domain.dish.DraftDish;
import be.kdg.backend.restaurant.domain.dish.FoodTags;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Entity
@Getter
@Setter
@Table(name = "draft_dish", schema = "kdg_restaurants")
public class DraftDishJpaEntity {

    @Id
    @GeneratedValue
    private UUID id;

    @Column(nullable = false)
    private UUID dishId; // links to the live dish

    private String name;

    @Enumerated(EnumType.STRING)
    private DishType dishType;

    @Embedded
    private FoodTags foodTags;

    private String description;

    private float price;

    private String imageUrl;

    @Enumerated(EnumType.STRING)
    private DishVisibility dishVisibility;

    private boolean published = false;

    private UUID restaurantId;


    public DraftDishJpaEntity() {}

    public DraftDishJpaEntity(DraftDish draft) {
        this.dishId = draft.getId().uuid();
        this.name = draft.getName();
        this.dishType = draft.getDishType();
        this.foodTags = draft.getFoodTags();
        this.description = draft.getDescription();
        this.price = draft.getPrice();
        this.imageUrl = draft.getImageUrl();
        this.dishVisibility = draft.getDishVisibility();
        this.published = draft.isPublished();
        this.restaurantId = draft.getRestaurantId().uuid();
    }
}
