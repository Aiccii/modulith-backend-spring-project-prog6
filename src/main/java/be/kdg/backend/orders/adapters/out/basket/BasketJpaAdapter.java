package be.kdg.backend.orders.adapters.out.basket;

import be.kdg.backend.orders.domain.*;
import be.kdg.backend.orders.ports.out.basket.*;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
@Transactional
public class BasketJpaAdapter implements LoadBasketPort, SaveBasketPort, DeleteBasketPort {

    private final BasketJpaRepository repository;

    public BasketJpaAdapter(BasketJpaRepository repository) {
        this.repository = repository;
    }

    @Override
    public Optional<Basket> loadById(BasketId id) {
        return repository.findById(id.uuid()).map(this::mapToDomain);
    }

    @Override
    public Optional<Basket> loadBySessionId(String sessionId) {
        return repository.findBySessionId(sessionId).map(this::mapToDomain);
    }

    @Override
    public Optional<Basket> loadByCustomerId(CustomerId customerId) {
        return repository.findByCustomerId(customerId.id()).map(this::mapToDomain);
    }

    @Override
    public Basket save(Basket basket) {
        BasketJpaEntity entity = mapToJpa(basket);
        BasketJpaEntity saved = repository.save(entity);
        return mapToDomain(saved);
    }

    @Override
    public void deleteById(BasketId id) {
        repository.deleteById(id.uuid());
    }

    @Override
    public void deleteBySessionId(String sessionId) {
        repository.deleteBySessionId(sessionId);
    }

    private Basket mapToDomain(BasketJpaEntity entity) {
        List<BasketItem> items = entity.getItems().stream()
                .map(item -> new BasketItem(
                        item.getDishId(),
                        item.getDishName(),
                        item.getPricePerItem(),
                        item.getQuantity()
                ))
                .collect(Collectors.toList());

        CustomerId customerId = entity.getCustomerId() != null
                ? new CustomerId(entity.getCustomerId())
                : null;

        return new Basket(
                BasketId.of(entity.getId()),
                entity.getRestaurantId(),
                entity.getSessionId(),
                customerId,
                items,
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );
    }

    private BasketJpaEntity mapToJpa(Basket basket) {
        BasketJpaEntity entity = new BasketJpaEntity(
                basket.getId().uuid(),
                basket.getRestaurantId(),
                basket.getSessionId(),
                basket.getCustomerId() != null ? basket.getCustomerId().id() : null,
                basket.getCreatedAt(),
                basket.getUpdatedAt()
        );

        basket.getItems().forEach(item -> {
            BasketItemJpaEntity itemEntity = new BasketItemJpaEntity(
                    item.dishId(),
                    item.dishName(),
                    item.pricePerItem(),
                    item.quantity()
            );
            entity.addItem(itemEntity);
        });

        return entity;
    }
}
