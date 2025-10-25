package be.kdg.backend.orders.ports.in;

public interface RejectOrderUseCase {
    void rejectOrder(RejectOrderCommand command);
}
