package be.kdg.backend.restaurant.adapters.out.owner;

import be.kdg.backend.restaurant.adapters.out.restaurant.RestaurantJpaEntity;
import be.kdg.backend.restaurant.domain.owner.Owner;
import be.kdg.backend.restaurant.domain.owner.OwnerId;
import be.kdg.backend.restaurant.domain.restaurant.Restaurant;
import be.kdg.backend.restaurant.domain.restaurant.RestaurantId;
import be.kdg.backend.restaurant.ports.out.owner.CreateOwnerPort;
import be.kdg.backend.restaurant.ports.out.owner.LoadOwnerPort;
import be.kdg.backend.restaurant.ports.out.owner.UpdateOwnerPort;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
@Slf4j
public class OwnerJpaAdapter implements CreateOwnerPort, UpdateOwnerPort, LoadOwnerPort {


    private final OwnerJpaRepository repository;


    public OwnerJpaAdapter(OwnerJpaRepository repository) {
        this.repository = repository;
    }

    /**
     * @param owner
     * @return
     */
    @Override
    public Owner create(Owner owner) {
        OwnerJpaEntity entity = mapToJpa(owner);

        OwnerJpaEntity jpaEntity = repository.save(entity);

        return mapToDomain(jpaEntity);
    }

    private Owner mapToDomain(OwnerJpaEntity jpaEntity) {
        return new Owner(
                OwnerId.of(jpaEntity.getId()),
                jpaEntity.getFirstName(),
                jpaEntity.getLastName(),
                jpaEntity.getEmail(),
                jpaEntity.getPassword(),
                jpaEntity.getRestaurantId() != null ? RestaurantId.of(jpaEntity.getRestaurantId()) : null
        );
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


    /**
     * @param id
     * @return
     */
    @Override
    public Optional<Owner> loadById(OwnerId id) {
        return repository.findById(id.uuid()).map(
                ownerJpaEntity ->
                        new Owner(OwnerId.of(ownerJpaEntity.getId()),
                                ownerJpaEntity.getFirstName(),
                                ownerJpaEntity.getLastName(),
                                ownerJpaEntity.getEmail(),
                                ownerJpaEntity.getPassword(),
                                RestaurantId.of(ownerJpaEntity.getRestaurantId())
                        )
        );
    }

    /**
     * @return
     */
    @Override
    public List<Owner> loadAll() {
        return repository.findAll().stream().map(
                this::mapToDomain
        ).toList();
    }

    /**
     * @param owner
     * @return
     */
    @Override
    public Owner updateOwner(Owner owner) {
        OwnerJpaEntity entity = mapToJpa(owner);

        OwnerJpaEntity jpaEntity = repository.save(entity);

        return mapToDomain(jpaEntity);
    }
}
