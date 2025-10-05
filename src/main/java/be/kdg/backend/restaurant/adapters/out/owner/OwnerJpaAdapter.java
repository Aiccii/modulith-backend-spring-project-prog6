package be.kdg.backend.restaurant.adapters.out.owner;

import be.kdg.backend.restaurant.adapters.out.restaurant.RestaurantJpaEntity;
import be.kdg.backend.restaurant.domain.owner.Owner;
import be.kdg.backend.restaurant.domain.restaurant.Restaurant;
import be.kdg.backend.restaurant.ports.out.owner.CreateOwnerPort;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
@Slf4j
public class OwnerJpaAdapter implements CreateOwnerPort {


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
                jpaEntity.getFirstName(),
                jpaEntity.getLastName(),
                jpaEntity.getEmail(),
                jpaEntity.getPassword()
        );
    }

    private OwnerJpaEntity mapToJpa(Owner owner) {
        OwnerJpaEntity entity = new OwnerJpaEntity();
        entity.setId(owner.getId() != null ? owner.getId().uuid() : UUID.randomUUID());
        entity.setFirstName(owner.getFirstName());
        entity.setLastName(owner.getLastName());
        entity.setEmail(owner.getEmail());
        entity.setPassword(owner.getPassword());
        return entity;
    }









}
