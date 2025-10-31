package be.kdg.backend.restaurant.ports.in.projection;

public interface OrderBusynessProjector {
    void project(OrderAcceptedProjectionCommand command);
    void project(OrderReadyProjectionCommand command);
    void project(OrderDeliveredProjectionCommand command);
}
