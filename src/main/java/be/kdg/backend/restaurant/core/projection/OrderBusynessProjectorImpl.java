package be.kdg.backend.restaurant.core.projection;

import be.kdg.backend.restaurant.domain.projection.OrderBusynessProjection;
import be.kdg.backend.restaurant.ports.in.projection.OrderAcceptedProjectionCommand;
import be.kdg.backend.restaurant.ports.in.projection.OrderBusynessProjector;
import be.kdg.backend.restaurant.ports.in.projection.OrderDeliveredProjectionCommand;
import be.kdg.backend.restaurant.ports.in.projection.OrderReadyProjectionCommand;
import be.kdg.backend.restaurant.ports.out.projection.LoadOrderBusynessProjectionPort;
import be.kdg.backend.restaurant.ports.out.projection.UpdateOrderBusynessProjectionPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class OrderBusynessProjectorImpl implements OrderBusynessProjector {

    private final Logger logger = LoggerFactory.getLogger(OrderBusynessProjectorImpl.class);
    private final LoadOrderBusynessProjectionPort loadProjectionPort;
    private final UpdateOrderBusynessProjectionPort updateProjectionPort;

    public OrderBusynessProjectorImpl(LoadOrderBusynessProjectionPort loadProjectionPort,
                                      UpdateOrderBusynessProjectionPort updateProjectionPort) {
        this.loadProjectionPort = loadProjectionPort;
        this.updateProjectionPort = updateProjectionPort;
    }

    @Override
    @Transactional
    public void project(OrderAcceptedProjectionCommand command) {
        OrderBusynessProjection projection = loadProjectionPort.loadBy(command.restaurantId())
                .orElse(new OrderBusynessProjection(command.restaurantId(), 0, 0, LocalDateTime.now()));

        projection.incrementOrdersNotReady();
        OrderBusynessProjection updated = updateProjectionPort.update(projection);
        logger.info("Projected order accepted: {}", updated);
    }

    @Override
    @Transactional
    public void project(OrderReadyProjectionCommand command) {
        OrderBusynessProjection projection = loadProjectionPort.loadBy(command.restaurantId())
                .orElse(new OrderBusynessProjection(command.restaurantId(), 0, 0, LocalDateTime.now()));

        projection.decrementOrdersNotReady();
        OrderBusynessProjection updated = updateProjectionPort.update(projection);
        logger.info("Projected order ready: {}", updated);
    }

    @Override
    @Transactional
    public void project(OrderDeliveredProjectionCommand command) {
        OrderBusynessProjection projection = loadProjectionPort.loadBy(command.restaurantId())
                .orElse(new OrderBusynessProjection(command.restaurantId(), 0, 0, LocalDateTime.now()));

        projection.decrementActiveOrders();
        OrderBusynessProjection updated = updateProjectionPort.update(projection);
        logger.info("Projected order delivered: {}", updated);
    }
}
