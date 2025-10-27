package be.kdg.backend.orders.core.order;

import be.kdg.backend.common.events.OrderAcceptedEvent;
import be.kdg.backend.orders.domain.Order;
import be.kdg.backend.orders.ports.in.order.AcceptOrderCommand;
import be.kdg.backend.orders.ports.in.order.AcceptOrderUseCase;
import be.kdg.backend.orders.ports.out.order.LoadOrderPort;
import be.kdg.backend.orders.ports.out.order.SaveOrderPort;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AcceptOrderUseCaseImpl implements AcceptOrderUseCase {

    private final LoadOrderPort loadOrderPort;
    private final SaveOrderPort saveOrderPort;
    private final ApplicationEventPublisher eventPublisher;

    public AcceptOrderUseCaseImpl(LoadOrderPort loadOrderPort, SaveOrderPort saveOrderPort, ApplicationEventPublisher eventPublisher) {
        this.loadOrderPort = loadOrderPort;
        this.saveOrderPort = saveOrderPort;
        this.eventPublisher = eventPublisher;
    }

    @Override
    @Transactional
    public void acceptOrder(AcceptOrderCommand command) {
        Order order = loadOrderPort.loadOrder(command.orderId())
                .orElseThrow(() -> new IllegalArgumentException("Order not found: " + command.orderId()));

        order.accept();
        saveOrderPort.saveOrder(order);

        // Publish event for external systems (via RabbitMQ)
        OrderAcceptedEvent event = new OrderAcceptedEvent(order.getId().id(), order.getRestaurantId());
        eventPublisher.publishEvent(event);
    }
}
