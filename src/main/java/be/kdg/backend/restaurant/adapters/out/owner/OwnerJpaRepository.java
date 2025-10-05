package be.kdg.backend.restaurant.adapters.out.owner;

import be.kdg.backend.restaurant.domain.owner.Owner;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface OwnerJpaRepository extends JpaRepository<OwnerJpaEntity, UUID> {
}
