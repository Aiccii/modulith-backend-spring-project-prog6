package be.kdg.backend.orders.ports.in;

public interface MarkOrderReadyUseCase {
    void markOrderReady(MarkOrderReadyCommand command);
}
