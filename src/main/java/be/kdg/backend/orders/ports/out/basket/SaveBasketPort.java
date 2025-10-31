package be.kdg.backend.orders.ports.out.basket;

import be.kdg.backend.orders.domain.Basket;

public interface SaveBasketPort {
    Basket save(Basket basket);
}
