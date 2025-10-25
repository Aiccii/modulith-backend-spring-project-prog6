package be.kdg.backend.orders.adapters.out;

import be.kdg.backend.orders.domain.Order;
import be.kdg.backend.orders.domain.OrderId;
import be.kdg.backend.orders.ports.out.DeleteOrderPort;
import be.kdg.backend.orders.ports.out.LoadOrderPort;
import be.kdg.backend.orders.ports.out.SaveOrderPort;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class OrderJpaAdapter implements LoadOrderPort, SaveOrderPort, DeleteOrderPort {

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
}
