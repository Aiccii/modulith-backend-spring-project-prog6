package be.kdg.backend.orders.ports.out.order;

import be.kdg.backend.orders.domain.Order;

public interface SaveOrderPort {
    void saveOrder(Order order);
}
