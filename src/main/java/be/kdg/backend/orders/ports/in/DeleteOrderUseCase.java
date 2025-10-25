package be.kdg.backend.orders.ports.in;

public interface DeleteOrderUseCase {
    void deleteOrder(DeleteOrderCommand command);
}
