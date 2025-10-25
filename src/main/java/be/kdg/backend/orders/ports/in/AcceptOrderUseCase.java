package be.kdg.backend.orders.ports.in;

public interface AcceptOrderUseCase {
    void acceptOrder(AcceptOrderCommand command);
}
