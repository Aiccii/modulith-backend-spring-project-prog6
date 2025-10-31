package be.kdg.backend.restaurant.adapters.out.projection;

import be.kdg.backend.restaurant.domain.projection.OrderBusynessProjection;
import be.kdg.backend.restaurant.ports.out.projection.LoadOrderBusynessProjectionPort;
import be.kdg.backend.restaurant.ports.out.projection.UpdateOrderBusynessProjectionPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class OrderBusynessProjectionJpaAdapter implements LoadOrderBusynessProjectionPort, UpdateOrderBusynessProjectionPort {

    private static final Logger log = LoggerFactory.getLogger(OrderBusynessProjectionJpaAdapter.class);

    private final OrderBusynessProjectionJpaRepository repository;

    public OrderBusynessProjectionJpaAdapter(OrderBusynessProjectionJpaRepository repository) {
        this.repository = repository;
    }

    @Override
    public Optional<OrderBusynessProjection> loadBy(UUID restaurantId) {
        return this.repository.findByRestaurantId(restaurantId)
                .map(entity -> new OrderBusynessProjection(
                        entity.getRestaurantId(),
                        entity.getOrdersNotReadyCount(),
                        entity.getTotalActiveOrdersCount(),
                        entity.getLastUpdated()
                ));
    }

    @Override
    public List<OrderBusynessProjection> loadAll() {
        List<OrderBusynessProjectionJpaEntity> entities = this.repository.findAll();
        return entities.stream()
                .map(entity -> new OrderBusynessProjection(
                        entity.getRestaurantId(),
                        entity.getOrdersNotReadyCount(),
                        entity.getTotalActiveOrdersCount(),
                        entity.getLastUpdated()
                ))
                .toList();
    }

    @Override
    public OrderBusynessProjection update(OrderBusynessProjection projection) {
        OrderBusynessProjectionJpaEntity entity = new OrderBusynessProjectionJpaEntity(
                projection.getRestaurantId(),
                projection.getOrdersNotReadyCount(),
                projection.getTotalActiveOrdersCount(),
                projection.getLastUpdated()
        );
        OrderBusynessProjectionJpaEntity saved = this.repository.save(entity);
        return new OrderBusynessProjection(
                saved.getRestaurantId(),
                saved.getOrdersNotReadyCount(),
                saved.getTotalActiveOrdersCount(),
                saved.getLastUpdated()
        );
    }
}
