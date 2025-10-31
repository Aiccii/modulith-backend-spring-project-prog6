package be.kdg.backend.restaurant.adapters.out.restaurant;

import be.kdg.backend.restaurant.domain.projection.RestaurantMenuProjection;
import be.kdg.backend.restaurant.domain.restaurant.RestaurantId;
import be.kdg.backend.restaurant.ports.out.projection.LoadRestaurantMenuProjectionPort;
import be.kdg.backend.restaurant.ports.out.projection.UpdateRestaurantMenuProjectionPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class RestaurantMenuProjectionJpaAdapter implements LoadRestaurantMenuProjectionPort, UpdateRestaurantMenuProjectionPort {

    private static final Logger log = LoggerFactory.getLogger(RestaurantMenuProjectionJpaAdapter.class);

    private final RestaurantMenuProjectionJpaRepository repository;

    public RestaurantMenuProjectionJpaAdapter(RestaurantMenuProjectionJpaRepository repository) {
        this.repository = repository;
    }

    @Override
    public Optional<RestaurantMenuProjection> loadBy(RestaurantId restaurantId) {
        return this.repository.findByRestaurantId(restaurantId.uuid())
                .map(entity -> new RestaurantMenuProjection(
                        RestaurantId.of(entity.getRestaurantId()),
                        entity.getRestaurantName(),
                        entity.getPublishedDishCount(),
                        entity.getOutOfStockDishCount(),
                        entity.getTotalDishCount(),
                        entity.getPriceRange()
                ));
    }

    @Override
    public List<RestaurantMenuProjection> loadAll() {
        List<RestaurantMenuProjectionJpaEntity> entities = this.repository.findAll();
        return entities.stream()
                .map(entity -> new RestaurantMenuProjection(
                        RestaurantId.of(entity.getRestaurantId()),
                        entity.getRestaurantName(),
                        entity.getPublishedDishCount(),
                        entity.getOutOfStockDishCount(),
                        entity.getTotalDishCount(),
                        entity.getPriceRange()
                ))
                .toList();
    }

    @Override
    public RestaurantMenuProjection update(RestaurantMenuProjection projection) {
        RestaurantMenuProjectionJpaEntity entity = new RestaurantMenuProjectionJpaEntity(
                projection.getRestaurantId().uuid(),
                projection.getRestaurantName(),
                projection.getPublishedDishCount(),
                projection.getOutOfStockDishCount(),
                projection.getTotalDishCount(),
                projection.getPriceRange()
        );
        RestaurantMenuProjectionJpaEntity saved = this.repository.save(entity);
        return new RestaurantMenuProjection(
                RestaurantId.of(saved.getRestaurantId()),
                saved.getRestaurantName(),
                saved.getPublishedDishCount(),
                saved.getOutOfStockDishCount(),
                saved.getTotalDishCount(),
                saved.getPriceRange()
        );
    }
}

