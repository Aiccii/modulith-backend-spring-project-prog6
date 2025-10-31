package be.kdg.backend.orders.adapters.out.order;

import be.kdg.backend.orders.domain.Order;
import be.kdg.backend.orders.domain.OrderId;
import be.kdg.backend.orders.domain.OrderStatus;
import be.kdg.backend.orders.ports.out.order.DeleteOrderPort;
import be.kdg.backend.orders.ports.out.order.LoadOrderPort;
import be.kdg.backend.orders.ports.out.order.LoadPendingOrdersPort;
import be.kdg.backend.orders.ports.out.order.LoadOrderByTrackingTokenPort;
import be.kdg.backend.orders.ports.out.order.LoadOrdersByRestaurantPort;
import be.kdg.backend.orders.ports.out.order.SaveOrderPort;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Component
public class OrderJpaAdapter implements LoadOrderPort, SaveOrderPort, DeleteOrderPort, LoadPendingOrdersPort, LoadOrderByTrackingTokenPort, LoadOrdersByRestaurantPort {

    private final OrderJpaRepository orderJpaRepository;

    public OrderJpaAdapter(OrderJpaRepository orderJpaRepository) {
        this.orderJpaRepository = orderJpaRepository;
    }

    @Override
    public Optional<Order> loadOrder(OrderId orderId) {
        return orderJpaRepository.findById(orderId.id())
                .map(OrderJpaEntity::toDomain);
    }

    @Override
    public void saveOrder(Order order) {
        OrderJpaEntity entity = new OrderJpaEntity(order);
        orderJpaRepository.save(entity);
    }

    @Override
    public void deleteOrder(OrderId orderId) {
        orderJpaRepository.deleteById(orderId.id());
    }

    @Override
    public List<Order> findPendingOrdersOlderThan(LocalDateTime threshold) {
        return orderJpaRepository.findByStatusAndCreatedAtBefore(OrderStatus.PENDING, threshold)
                .stream()
                .map(OrderJpaEntity::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<Order> loadByTrackingToken(String trackingToken) {
        return orderJpaRepository.findByTrackingToken(trackingToken)
                .map(OrderJpaEntity::toDomain);
    }

    @Override
    public List<Order> loadByRestaurantId(UUID restaurantId) {
        return orderJpaRepository.findByRestaurantId(restaurantId)
                .stream()
                .map(OrderJpaEntity::toDomain)
                .collect(Collectors.toList());
    }
}
