package be.kdg.backend.orders.ports.out.basket;

import be.kdg.backend.orders.domain.Basket;
import be.kdg.backend.orders.domain.BasketId;
import be.kdg.backend.orders.domain.CustomerId;

import java.util.Optional;

public interface LoadBasketPort {
    Optional<Basket> loadById(BasketId id);
    Optional<Basket> loadBySessionId(String sessionId);
    Optional<Basket> loadByCustomerId(CustomerId customerId);
}
