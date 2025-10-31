package be.kdg.backend.orders.ports.out.basket;

import be.kdg.backend.orders.domain.BasketId;

public interface DeleteBasketPort {
    void deleteById(BasketId id);
    void deleteBySessionId(String sessionId);
}
