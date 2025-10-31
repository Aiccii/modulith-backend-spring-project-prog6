package be.kdg.backend.restaurant.adapters.out.draftDish;

import be.kdg.backend.restaurant.domain.dish.*;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Entity
@Getter
@Setter
@Table(name = "draft_dish", schema = "kdg_restaurants")
public class DraftDishJpaEntity {

    @Id
    private UUID id;

    @Column
    private UUID dishId;

    private String name;

    @Enumerated(EnumType.STRING)
    private DishType dishType;

    @ElementCollection(targetClass = FoodTags.class, fetch = FetchType.EAGER)
    @CollectionTable(name = "draft_dish_food_tags", schema = "kdg_restaurants", joinColumns = @JoinColumn(name = "draft_dish_id"))
    @Enumerated(EnumType.STRING)
    @Column(name = "food_tag")
    private Set<FoodTags> foodTags = new HashSet<>();

    private String description;

    private float price;

    private String imageUrl;

    @Enumerated(EnumType.STRING)
    private DishVisibility dishVisibility;

    private boolean published = false;

    private UUID restaurantId;

    @Enumerated(EnumType.STRING)
    private DishStatusActions dishStatusActions;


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
