package be.kdg.backend.orders.ports.out.order;

import be.kdg.backend.orders.domain.Order;

import java.util.Optional;

public interface LoadOrderByTrackingTokenPort {
    Optional<Order> loadByTrackingToken(String trackingToken);
}
