package be.kdg.backend.restaurant.adapters.out.draftDish;

import be.kdg.backend.restaurant.adapters.out.owner.OwnerJpaEntity;
import be.kdg.backend.restaurant.domain.dish.Dish;
import be.kdg.backend.restaurant.domain.dish.DishId;
import be.kdg.backend.restaurant.domain.dish.DraftDish;
import be.kdg.backend.restaurant.domain.dish.DraftDishId;
import be.kdg.backend.restaurant.domain.owner.Owner;
import be.kdg.backend.restaurant.domain.restaurant.RestaurantId;
import be.kdg.backend.restaurant.ports.out.dish.CreateDishPort;
import be.kdg.backend.restaurant.ports.out.dish.DeleteDishPort;
import be.kdg.backend.restaurant.ports.out.dish.LoadDishPort;
import be.kdg.backend.restaurant.ports.out.dish.UpdateDishPort;
import be.kdg.backend.restaurant.ports.out.dishDraft.CreateDraftDishPort;
import be.kdg.backend.restaurant.ports.out.dishDraft.DeleteDraftDishPort;
import be.kdg.backend.restaurant.ports.out.dishDraft.LoadDraftDishPort;
import be.kdg.backend.restaurant.ports.out.dishDraft.UpdateDraftDishPort;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
@Slf4j
public class DraftDishJpaAdapter implements CreateDraftDishPort, UpdateDraftDishPort, LoadDraftDishPort, DeleteDraftDishPort {

    private final DraftDishJpaRepository repository;

    public DraftDishJpaAdapter(DraftDishJpaRepository repository) {
        this.repository = repository;
    }


    @Override
    public DraftDish create(DraftDish draftDish) {
        DraftDishJpaEntity entity = mapToJpa(draftDish);
        DraftDishJpaEntity saved = repository.save(entity);
        return mapToDomain(saved);
    }


    @Override
    public DraftDish update(DraftDish draftDish) {
        DraftDishJpaEntity entity = mapToJpa(draftDish);
        DraftDishJpaEntity saved = repository.save(entity);
        return mapToDomain(saved);
    }


    @Override
    public void deleteDraftDish(DraftDish draftDish) {
        repository.deleteById(draftDish.getId().uuid());
    }


    @Override
    public Optional<DraftDish> loadById(DraftDishId id) {
        return repository.findById(id.uuid())
                .map(this::mapToDomain);
    }


    public List<DraftDish> loadAll() {
        return repository.findAll().stream()
                .map(this::mapToDomain)
                .toList();
    }

    /**
     * @param restaurantId
     * @return
     */
    @Override
    public List<DraftDish> loadAllByRestaurant(RestaurantId restaurantId) {
        System.err.println("not ok");
        return repository.findAllByRestaurantId(restaurantId.uuid()).stream().map(this::mapToDomain).toList();
    }


    private DraftDish mapToDomain(DraftDishJpaEntity entity) {
        DraftDish draft = new DraftDish(
                new DraftDishId(entity.getId()),
                new DishId(entity.getDishId()),
                new RestaurantId(entity.getRestaurantId()),
                entity.getName(),
                entity.getDishType(),
                entity.getFoodTags(),
                entity.getDescription(),
                entity.getPrice(),
                entity.getImageUrl(),
                entity.getDishVisibility(),
                entity.getDishStatusActions()
        );
        draft.setPublished(entity.isPublished());
        return draft;
    }


    private DraftDishJpaEntity mapToJpa(DraftDish draft) {
        DraftDishJpaEntity entity = new DraftDishJpaEntity();
        entity.setId(draft.getId() != null ? draft.getId().uuid() : UUID.randomUUID());
        entity.setDishId(draft.getBaseDishId() != null ? draft.getBaseDishId().uuid() : null);
        entity.setName(draft.getName());
        entity.setDishType(draft.getDishType());
        entity.setFoodTags(draft.getFoodTags());
        entity.setDescription(draft.getDescription());
        entity.setPrice(draft.getPrice());
        entity.setImageUrl(draft.getImageUrl());
        entity.setDishVisibility(draft.getDishVisibility());
        entity.setRestaurantId(draft.getRestaurantId().uuid());
        entity.setPublished(draft.isPublished());
        entity.setDishStatusActions(draft.getDishStatusActions());
        return entity;
    }

    private OwnerJpaEntity mapToJpa(Owner owner) {
        OwnerJpaEntity entity = new OwnerJpaEntity();
        entity.setId(owner.getId() != null ? owner.getId().uuid() : UUID.randomUUID());
        entity.setFirstName(owner.getFirstName());
        entity.setLastName(owner.getLastName());
        entity.setEmail(owner.getEmail());
        entity.setPassword(owner.getPassword());

        System.out.println(entity.getRestaurantId());
        if (owner.getRestaurantId() != null) {
            entity.setRestaurantId(owner.getRestaurantId().uuid());
        }
        return entity;
    }
}
