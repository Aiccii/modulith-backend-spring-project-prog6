package be.kdg.backend.restaurant.adapters.in.listeners;

import be.kdg.backend.common.events.OrderAcceptedEvent;
import be.kdg.backend.common.events.OrderDeliveredEvent;
import be.kdg.backend.common.events.OrderReadyEvent;
import be.kdg.backend.restaurant.ports.in.projection.OrderAcceptedProjectionCommand;
import be.kdg.backend.restaurant.ports.in.projection.OrderBusynessProjector;
import be.kdg.backend.restaurant.ports.in.projection.OrderDeliveredProjectionCommand;
import be.kdg.backend.restaurant.ports.in.projection.OrderReadyProjectionCommand;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.modulith.events.ApplicationModuleListener;
import org.springframework.stereotype.Component;

@Component
public class OrderBusynessProjectionUpdater {

    private final Logger logger = LoggerFactory.getLogger(OrderBusynessProjectionUpdater.class);
    private final OrderBusynessProjector orderBusynessProjector;

    public OrderBusynessProjectionUpdater(OrderBusynessProjector orderBusynessProjector) {
        this.orderBusynessProjector = orderBusynessProjector;
    }

    @ApplicationModuleListener
    public void on(OrderAcceptedEvent event) {
        logger.info("Order accepted event received: {}", event);
        orderBusynessProjector.project(new OrderAcceptedProjectionCommand(event.restaurantId()));
    }

    @ApplicationModuleListener
    public void on(OrderReadyEvent event) {
        logger.info("Order ready event received: {}", event);
        orderBusynessProjector.project(new OrderReadyProjectionCommand(event.restaurantId()));
    }

    @ApplicationModuleListener
    public void on(OrderDeliveredEvent event) {
        logger.info("Order delivered event received: {}", event);
        orderBusynessProjector.project(new OrderDeliveredProjectionCommand(event.restaurantId()));
    }
}
