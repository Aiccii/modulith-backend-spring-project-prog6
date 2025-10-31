package be.kdg.backend.orders.core.order;

import be.kdg.backend.common.events.OrderPickedUpEvent;
import be.kdg.backend.orders.domain.Order;
import be.kdg.backend.orders.ports.in.order.MarkOrderPickedUpCommand;
import be.kdg.backend.orders.ports.in.order.MarkOrderPickedUpUseCase;
import be.kdg.backend.orders.ports.out.order.LoadOrderPort;
import be.kdg.backend.orders.ports.out.order.SaveOrderPort;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Slf4j
public class MarkOrderPickedUpUseCaseImpl implements MarkOrderPickedUpUseCase {

    private final LoadOrderPort loadOrderPort;
    private final SaveOrderPort updateOrderPort;
    private final ApplicationEventPublisher eventPublisher;

    public MarkOrderPickedUpUseCaseImpl(LoadOrderPort loadOrderPort, SaveOrderPort updateOrderPort, ApplicationEventPublisher eventPublisher) {
        this.loadOrderPort = loadOrderPort;
        this.updateOrderPort = updateOrderPort;
        this.eventPublisher = eventPublisher;
    }

    @Override
    @Transactional
    public void markOrderPickedUp(MarkOrderPickedUpCommand command) {
        Order order = loadOrderPort.loadOrder(command.orderId())
                .orElseThrow(() -> new IllegalArgumentException("Order not found: " + command.orderId()));

        order.markPickedUp();
        updateOrderPort.saveOrder(order);

        // Publish event to RabbitMQ via @Externalized annotation
        eventPublisher.publishEvent(new OrderPickedUpEvent(order.getRestaurantId(), command.orderId().id()));

        log.info("Order {} marked as picked up for restaurant {} - event published to RabbitMQ",
                command.orderId().id(), order.getRestaurantId());
    }
}
