package be.kdg.backend.orders.adapters.in;

import be.kdg.backend.common.config.RabbitMQToplogy;
import be.kdg.backend.common.events.OrderDeliveredEvent;
import be.kdg.backend.common.events.OrderPickedUpEvent;
import be.kdg.backend.orders.domain.OrderId;
import be.kdg.backend.orders.ports.in.order.MarkOrderDeliveredCommand;
import be.kdg.backend.orders.ports.in.order.MarkOrderDeliveredUseCase;
import be.kdg.backend.orders.ports.in.order.MarkOrderPickedUpCommand;
import be.kdg.backend.orders.ports.in.order.MarkOrderPickedUpUseCase;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class CustomerOrderCreatedListener {

    private final MarkOrderPickedUpUseCase markOrderPickedUpUseCase;
    private final MarkOrderDeliveredUseCase markOrderDeliveredUseCase;
    private final ApplicationEventPublisher eventPublisher;

    public CustomerOrderCreatedListener(MarkOrderPickedUpUseCase markOrderPickedUpUseCase,
                                       MarkOrderDeliveredUseCase markOrderDeliveredUseCase,
                                       ApplicationEventPublisher eventPublisher) {
        this.markOrderPickedUpUseCase = markOrderPickedUpUseCase;
        this.markOrderDeliveredUseCase = markOrderDeliveredUseCase;
        this.eventPublisher = eventPublisher;
    }

    @RabbitListener(queues = RabbitMQToplogy.DELIVERY_EVENTS_QUEUE)
    public void handleOrderPickedUp(OrderPickedUpEvent event) {
        log.info("Received OrderPickedUpEvent from delivery service: orderId={}, restaurantId={}",
                event.orderId(), event.restaurantId());

        try {
            markOrderPickedUpUseCase.markOrderPickedUp(new MarkOrderPickedUpCommand(new OrderId(event.orderId())));
            log.info("Order {} successfully marked as picked up", event.orderId());
        } catch (Exception e) {
            log.error("Failed to mark order {} as picked up: {}", event.orderId(), e.getMessage(), e);
        }
    }

    @RabbitListener(queues = RabbitMQToplogy.DELIVERY_EVENTS_QUEUE)
    public void handleOrderDelivered(OrderDeliveredEvent event) {
        log.info("Received OrderDeliveredEvent from delivery service: orderId={}, restaurantId={}",
                event.orderId(), event.restaurantId());

        try {
            markOrderDeliveredUseCase.markOrderDelivered(new MarkOrderDeliveredCommand(new OrderId(event.orderId())));

            // Publish internal event for OrderBusynessProjection
            eventPublisher.publishEvent(event);

            log.info("Order {} successfully marked as delivered", event.orderId());
        } catch (Exception e) {
            log.error("Failed to mark order {} as delivered: {}", event.orderId(), e.getMessage(), e);
        }
    }
}
