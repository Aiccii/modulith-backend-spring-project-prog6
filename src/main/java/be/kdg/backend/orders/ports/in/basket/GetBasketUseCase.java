package be.kdg.backend.orders.ports.in.basket;

import be.kdg.backend.orders.domain.Basket;

import java.util.Optional;

public interface GetBasketUseCase {
    Optional<Basket> getBasket(GetBasketQuery query);
}
