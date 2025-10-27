package be.kdg.backend.orders.ports.in.order;

public interface DeleteOrderUseCase {
    void deleteOrder(DeleteOrderCommand command);
}
