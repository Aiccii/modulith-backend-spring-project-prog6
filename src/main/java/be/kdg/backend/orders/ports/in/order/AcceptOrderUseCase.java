package be.kdg.backend.orders.ports.in.order;

public interface AcceptOrderUseCase {
    void acceptOrder(AcceptOrderCommand command);
}
