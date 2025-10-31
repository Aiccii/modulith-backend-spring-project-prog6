package be.kdg.backend.orders.ports.in.order;

public interface MarkOrderDeliveredUseCase {
    void markOrderDelivered(MarkOrderDeliveredCommand command);
}
