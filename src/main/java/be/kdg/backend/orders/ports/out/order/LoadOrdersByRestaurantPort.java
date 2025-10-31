package be.kdg.backend.orders.ports.out.order;

import be.kdg.backend.orders.domain.Order;

import java.util.List;
import java.util.UUID;

public interface LoadOrdersByRestaurantPort {
    List<Order> loadByRestaurantId(UUID restaurantId);
}
