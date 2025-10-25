package be.kdg.backend.orders.ports.out;

import be.kdg.backend.orders.domain.OrderId;

public interface DeleteOrderPort {
    void deleteOrder(OrderId orderId);
}
