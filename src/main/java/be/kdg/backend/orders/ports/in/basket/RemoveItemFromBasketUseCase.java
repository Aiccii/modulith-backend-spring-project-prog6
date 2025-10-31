package be.kdg.backend.orders.ports.in.basket;

import be.kdg.backend.orders.domain.Basket;

public interface RemoveItemFromBasketUseCase {
    Basket removeItem(RemoveItemFromBasketCommand command);
}
