package be.kdg.backend.orders.core.order;

import be.kdg.backend.orders.ports.in.order.DeleteOrderCommand;
import be.kdg.backend.orders.ports.in.order.DeleteOrderUseCase;
import be.kdg.backend.orders.ports.out.order.DeleteOrderPort;
import be.kdg.backend.orders.ports.out.order.LoadOrderPort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class DeleteOrderUseCaseImpl implements DeleteOrderUseCase {

    private final LoadOrderPort loadOrderPort;
    private final DeleteOrderPort deleteOrderPort;

    public DeleteOrderUseCaseImpl(LoadOrderPort loadOrderPort, DeleteOrderPort deleteOrderPort) {
        this.loadOrderPort = loadOrderPort;
        this.deleteOrderPort = deleteOrderPort;
    }

    @Override
    @Transactional
    public void deleteOrder(DeleteOrderCommand command) {
        // Verify order exists before deleting
        loadOrderPort.loadOrder(command.orderId())
                .orElseThrow(() -> new IllegalArgumentException("Order not found: " + command.orderId()));

        deleteOrderPort.deleteOrder(command.orderId());
    }
}
