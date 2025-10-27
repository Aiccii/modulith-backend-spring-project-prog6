package be.kdg.backend.orders.ports.out.order;

import be.kdg.backend.orders.domain.Order;
import be.kdg.backend.orders.domain.OrderId;

import java.util.Optional;

public interface LoadOrderPort {
    Optional<Order> loadOrder(OrderId orderId);
}
