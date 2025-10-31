package be.kdg.backend.orders.ports.in.order;

public interface MarkOrderPickedUpUseCase {
    void markOrderPickedUp(MarkOrderPickedUpCommand command);
}
