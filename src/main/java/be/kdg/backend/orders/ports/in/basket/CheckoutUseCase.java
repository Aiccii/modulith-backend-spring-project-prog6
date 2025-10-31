package be.kdg.backend.orders.ports.in.basket;

import be.kdg.backend.orders.domain.OrderId;

public interface CheckoutUseCase {
    OrderId checkout(CheckoutCommand command);
}
