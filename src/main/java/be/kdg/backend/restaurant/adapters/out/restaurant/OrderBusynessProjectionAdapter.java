package be.kdg.backend.restaurant.adapters.out.restaurant;

import be.kdg.backend.restaurant.adapters.out.projection.OrderBusynessProjectionJpaEntity;
import be.kdg.backend.restaurant.adapters.out.projection.OrderBusynessProjectionJpaRepository;
import be.kdg.backend.restaurant.domain.projection.OrderBusynessProjection;
import be.kdg.backend.restaurant.ports.out.restaurant.LoadOrderBusynessProjectionPort;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.UUID;

@Component
public class OrderBusynessProjectionAdapter implements LoadOrderBusynessProjectionPort {

    private final OrderBusynessProjectionJpaRepository repository;

    public OrderBusynessProjectionAdapter(OrderBusynessProjectionJpaRepository repository) {
        this.repository = repository;
    }

    @Override
    public Optional<OrderBusynessProjection> loadByRestaurantId(UUID restaurantId) {
        return repository.findById(restaurantId)
                .map(OrderBusynessProjectionJpaEntity::toDomain);
    }
}
