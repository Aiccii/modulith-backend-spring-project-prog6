package be.kdg.backend.restaurant.adapters.out.draftDish;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface DraftDishJpaRepository extends JpaRepository<DraftDishJpaEntity, UUID> {
}
