package be.kdg.backend.orders.adapters.in.listeners;

import be.kdg.backend.orders.domain.Order;
import be.kdg.backend.orders.domain.OrderId;
import be.kdg.backend.orders.ports.in.order.RejectOrderCommand;
import be.kdg.backend.orders.ports.in.order.RejectOrderUseCase;
import be.kdg.backend.orders.ports.out.order.LoadPendingOrdersPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Component
public class ScheduledOrderAutoDecline {

    private static final Logger log = LoggerFactory.getLogger(ScheduledOrderAutoDecline.class);
    private static final int AUTO_DECLINE_TIMEOUT_MINUTES = 5;
    private static final String AUTO_DECLINE_REASON = "Order automatically declined due to timeout (no response within 5 minutes)";

    private final LoadPendingOrdersPort loadPendingOrdersPort;
    private final RejectOrderUseCase rejectOrderUseCase;

    public ScheduledOrderAutoDecline(LoadPendingOrdersPort loadPendingOrdersPort,
                                     RejectOrderUseCase rejectOrderUseCase) {
        this.loadPendingOrdersPort = loadPendingOrdersPort;
        this.rejectOrderUseCase = rejectOrderUseCase;
    }

    /**
     * Runs every 30 seconds to check for orders that need to be auto-declined
     * Auto-declines orders that have been pending for more than 5 minutes
     */
    @Scheduled(fixedRate = 30_000, initialDelay = 10_000)
    @Transactional
    public void autoDeclinePendingOrders() {
        log.debug("Checking for orders to auto-decline...");

        LocalDateTime threshold = LocalDateTime.now().minusMinutes(AUTO_DECLINE_TIMEOUT_MINUTES);
        List<Order> pendingOrders = loadPendingOrdersPort.findPendingOrdersOlderThan(threshold);

        if (pendingOrders.isEmpty()) {
            log.debug("No orders to auto-decline");
            return;
        }

        log.info("Found {} order(s) to auto-decline", pendingOrders.size());

        for (Order order : pendingOrders) {
            try {
                RejectOrderCommand command = new RejectOrderCommand(
                        order.getId(),
                        AUTO_DECLINE_REASON
                );
                rejectOrderUseCase.rejectOrder(command);
                log.info("Auto-declined order {} for restaurant {} (created at: {})",
                        order.getId().id(),
                        order.getRestaurantId(),
                        order.getCreatedAt());
            } catch (Exception e) {
                log.error("Failed to auto-decline order {}: {}",
                        order.getId().id(), e.getMessage(), e);
            }
        }
    }
}
