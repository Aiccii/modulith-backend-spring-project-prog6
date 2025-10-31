package be.kdg.backend.restaurant.adapters.out.dish;

import be.kdg.backend.restaurant.adapters.out.owner.OwnerJpaEntity;
import be.kdg.backend.restaurant.domain.dish.Dish;
import be.kdg.backend.restaurant.domain.dish.DishId;
import be.kdg.backend.restaurant.domain.owner.Owner;
import be.kdg.backend.restaurant.domain.owner.OwnerId;
import be.kdg.backend.restaurant.domain.restaurant.RestaurantId;
import be.kdg.backend.restaurant.ports.out.dish.CreateDishPort;
import be.kdg.backend.restaurant.ports.out.dish.DeleteDishPort;
import be.kdg.backend.restaurant.ports.out.dish.LoadDishPort;
import be.kdg.backend.restaurant.ports.out.dish.UpdateDishPort;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
@Slf4j
public class DishJpaAdapter implements CreateDishPort, UpdateDishPort, LoadDishPort, DeleteDishPort {


    private final DishJpaRepository repository;


    public DishJpaAdapter(DishJpaRepository repository) {
        this.repository = repository;
    }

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
        UUID id = (dish.getDishId() != null && dish.getDishId().uuid() != null)
                ? dish.getDishId().uuid()
                : DishId.create().uuid();
        entity.setId(id);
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


    @Override
    public void deleteDish(Dish dish) {
        repository.deleteById(dish.getDishId().uuid());
    }

    @Override
    public Optional<Dish> loadById(DishId id) {
        return repository.findById(id.uuid()).map(
                dishJpaEntity ->
                new Dish(DishId.of(dishJpaEntity.getId()),
                        dishJpaEntity.getName(),
                        dishJpaEntity.getDishType(),
                        dishJpaEntity.getFoodTags(),
                        dishJpaEntity.getDescription(),
                        dishJpaEntity.getPrice(),
                        dishJpaEntity.getImageUrl(),
                        dishJpaEntity.getDishVisibility(),
                        RestaurantId.of(dishJpaEntity.getRestaurantId())
                )
        );
    }

    @Override
    public List<Dish> loadAll() {
        return repository.findAll().stream().map(
                dishJpaEntity ->
                        new Dish(DishId.of(dishJpaEntity.getId()),
                                dishJpaEntity.getName(),
                                dishJpaEntity.getDishType(),
                                dishJpaEntity.getFoodTags(),
                                dishJpaEntity.getDescription(),
                                dishJpaEntity.getPrice(),
                                dishJpaEntity.getImageUrl(),
                                dishJpaEntity.getDishVisibility(),
                                RestaurantId.of(dishJpaEntity.getRestaurantId())
        )).toList();
    }

    @Override
    public List<Dish> loadAllByRestaurant(RestaurantId restaurantId) {
        return repository.findAllByRestaurantId(restaurantId.uuid())
                .stream()
                .map(entity -> new Dish(
                        DishId.of(entity.getId()),
                        entity.getName(),
                        entity.getDishType(),
                        entity.getFoodTags(),
                        entity.getDescription(),
                        entity.getPrice(),
                        entity.getImageUrl(),
                        entity.getDishVisibility(),
                        RestaurantId.of(entity.getRestaurantId())
                ))
                .toList();
    }

    @Override
    public Dish update(Dish dish) {
        DishJpaEntity entity = mapToJpa(dish);

        DishJpaEntity jpaEntity = repository.save(entity);

        return mapToDomain(jpaEntity);
    }

    @Override
    public long countPublishedDishesByRestaurant(RestaurantId restaurantId) {
        return repository.countByRestaurantIdAndDishVisibility(
                restaurantId.uuid(),
                be.kdg.backend.restaurant.domain.dish.DishVisibility.PUBLISHED
        );
    }
}
