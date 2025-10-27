package be.kdg.backend.orders.core.order;

import be.kdg.backend.common.events.OrderReadyEvent;
import be.kdg.backend.orders.domain.Order;
import be.kdg.backend.orders.ports.in.order.MarkOrderReadyCommand;
import be.kdg.backend.orders.ports.in.order.MarkOrderReadyUseCase;
import be.kdg.backend.orders.ports.out.order.LoadOrderPort;
import be.kdg.backend.orders.ports.out.order.SaveOrderPort;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class MarkOrderReadyUseCaseImpl implements MarkOrderReadyUseCase {

    private final LoadOrderPort loadOrderPort;
    private final SaveOrderPort saveOrderPort;
    private final ApplicationEventPublisher eventPublisher;

    public MarkOrderReadyUseCaseImpl(LoadOrderPort loadOrderPort, SaveOrderPort saveOrderPort, ApplicationEventPublisher eventPublisher) {
        this.loadOrderPort = loadOrderPort;
        this.saveOrderPort = saveOrderPort;
        this.eventPublisher = eventPublisher;
    }

    @Override
    @Transactional
    public void markOrderReady(MarkOrderReadyCommand command) {
        Order order = loadOrderPort.loadOrder(command.orderId())
                .orElseThrow(() -> new IllegalArgumentException("Order not found: " + command.orderId()));

        order.markReady();
        saveOrderPort.saveOrder(order);

        // Publish event for external systems (via RabbitMQ)
        OrderReadyEvent event = new OrderReadyEvent(order.getId().id(), order.getRestaurantId());
        eventPublisher.publishEvent(event);
    }
}
