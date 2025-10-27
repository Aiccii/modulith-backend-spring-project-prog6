package be.kdg.backend.orders.core.order;

import be.kdg.backend.orders.domain.CustomerId;
import be.kdg.backend.orders.domain.Order;
import be.kdg.backend.orders.domain.OrderId;
import be.kdg.backend.orders.ports.in.order.CreateOrderCommand;
import be.kdg.backend.orders.ports.in.order.CreateOrderUseCase;
import be.kdg.backend.orders.ports.out.order.SaveOrderPort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class CreateOrderUseCaseImpl implements CreateOrderUseCase {

    private final SaveOrderPort saveOrderPort;

    public CreateOrderUseCaseImpl(SaveOrderPort saveOrderPort) {
        this.saveOrderPort = saveOrderPort;
    }

    @Override
    @Transactional
    public OrderId createOrder(CreateOrderCommand command) {
        OrderId orderId = new OrderId(UUID.randomUUID());
        CustomerId customerId = new CustomerId(command.customerId());

        Order order = new Order(orderId, command.restaurantId(), customerId);
        saveOrderPort.saveOrder(order);

        return orderId;
    }
}
