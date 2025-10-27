package be.kdg.backend.orders.core.order;

import be.kdg.backend.common.events.OrderRejectedEvent;
import be.kdg.backend.orders.domain.Order;
import be.kdg.backend.orders.ports.in.order.RejectOrderCommand;
import be.kdg.backend.orders.ports.in.order.RejectOrderUseCase;
import be.kdg.backend.orders.ports.out.order.LoadOrderPort;
import be.kdg.backend.orders.ports.out.order.SaveOrderPort;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class RejectOrderUseCaseImpl implements RejectOrderUseCase {

    private final LoadOrderPort loadOrderPort;
    private final SaveOrderPort saveOrderPort;
    private final ApplicationEventPublisher eventPublisher;

    public RejectOrderUseCaseImpl(LoadOrderPort loadOrderPort, SaveOrderPort saveOrderPort, ApplicationEventPublisher eventPublisher) {
        this.loadOrderPort = loadOrderPort;
        this.saveOrderPort = saveOrderPort;
        this.eventPublisher = eventPublisher;
    }

    @Override
    @Transactional
    public void rejectOrder(RejectOrderCommand command) {
        Order order = loadOrderPort.loadOrder(command.orderId())
                .orElseThrow(() -> new IllegalArgumentException("Order not found: " + command.orderId()));

        order.reject(command.rejectionReason());
        saveOrderPort.saveOrder(order);

        // Publish event for external systems (via RabbitMQ)
        OrderRejectedEvent event = new OrderRejectedEvent(order.getId().id(), order.getRestaurantId(), command.rejectionReason());
        eventPublisher.publishEvent(event);
    }
}
