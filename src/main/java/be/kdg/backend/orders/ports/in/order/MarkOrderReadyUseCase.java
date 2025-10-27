package be.kdg.backend.orders.ports.in.order;

public interface MarkOrderReadyUseCase {
    void markOrderReady(MarkOrderReadyCommand command);
}
