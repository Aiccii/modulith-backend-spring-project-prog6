package be.kdg.backend.orders.ports.out.order;

import be.kdg.backend.orders.domain.Order;

import java.time.LocalDateTime;
import java.util.List;

public interface LoadPendingOrdersPort {
    List<Order> findPendingOrdersOlderThan(LocalDateTime threshold);
}
