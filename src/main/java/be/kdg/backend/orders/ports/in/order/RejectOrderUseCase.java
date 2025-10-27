package be.kdg.backend.orders.ports.in.order;

public interface RejectOrderUseCase {
    void rejectOrder(RejectOrderCommand command);
}
