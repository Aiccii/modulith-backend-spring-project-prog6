package be.kdg.backend.restaurant.adapters.out.dish;

import be.kdg.backend.restaurant.adapters.out.owner.OwnerJpaEntity;
import be.kdg.backend.restaurant.domain.dish.Dish;
import be.kdg.backend.restaurant.domain.dish.DishId;
import be.kdg.backend.restaurant.domain.owner.Owner;
import be.kdg.backend.restaurant.ports.out.dish.CreateDishPort;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
@Slf4j
public class DishJpaAdapter implements CreateDishPort {


    private final DishJpaRepository repository;


    public DishJpaAdapter(DishJpaRepository repository) {
        this.repository = repository;
    }

    /**
     * @param dish
     * @return
     */
    @Override
    public Dish create(Dish dish) {
        DishJpaEntity entity = mapToJpa(dish);

        DishJpaEntity jpaEntity = repository.save(entity);

        return mapToDomain(jpaEntity);
    }


    private Dish mapToDomain(DishJpaEntity jpaEntity) {
        return new Dish(
                DishId.of(jpaEntity.getId()),
                jpaEntity.getName(),
                jpaEntity.getDishType(),
                jpaEntity.getFoodTags(),
                jpaEntity.getDescription(),
                jpaEntity.getPrice(),
                jpaEntity.getImageUrl(),
                jpaEntity.getDishVisibility()
        );
    }


    private DishJpaEntity mapToJpa(Dish dish) {
        DishJpaEntity entity = new DishJpaEntity();
        entity.setId(dish.getDishId() != null ? dish.getDishId().uuid() : UUID.randomUUID());
        entity.setName(dish.getName());
        entity.setDishType(dish.getDishType());
        entity.setFoodTags(dish.getFoodTags());
        entity.setDescription(dish.getDescription());
        entity.setPrice(dish.getPrice());
        entity.setImageUrl(dish.getImageUrl());
        entity.setDishVisibility(dish.getDishVisibility());
        entity.setRestaurantId(dish.getRestaurantId().uuid());
        return entity;
    }



}
