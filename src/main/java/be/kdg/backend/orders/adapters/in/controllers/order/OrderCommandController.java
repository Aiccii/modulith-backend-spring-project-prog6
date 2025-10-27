package be.kdg.backend.orders.adapters.in.controllers.order;

import be.kdg.backend.orders.domain.OrderId;
import be.kdg.backend.orders.ports.in.order.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
public class OrderCommandController {


    private final CreateOrderUseCase createOrderUseCase;
    private final AcceptOrderUseCase acceptOrderUseCase;
    private final RejectOrderUseCase rejectOrderUseCase;
    private final MarkOrderReadyUseCase markOrderReadyUseCase;
    private final DeleteOrderUseCase deleteOrderUseCase;

    public OrderCommandController(CreateOrderUseCase createOrderUseCase,
                                     AcceptOrderUseCase acceptOrderUseCase,
                                     RejectOrderUseCase rejectOrderUseCase,
                                     MarkOrderReadyUseCase markOrderReadyUseCase,
                                     DeleteOrderUseCase deleteOrderUseCase) {
        this.createOrderUseCase = createOrderUseCase;
        this.acceptOrderUseCase = acceptOrderUseCase;
        this.rejectOrderUseCase = rejectOrderUseCase;
        this.markOrderReadyUseCase = markOrderReadyUseCase;
        this.deleteOrderUseCase = deleteOrderUseCase;
    }


    @PostMapping("/create-order")
    @PreAuthorize("hasRole('customer')")
    public ResponseEntity<OrderCreatedResponse> createOrder(@RequestBody CreateOrderRequest request) {
        CreateOrderCommand command = new CreateOrderCommand(request.restaurantId(), request.customerId());
        OrderId orderId = createOrderUseCase.createOrder(command);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new OrderCreatedResponse(orderId.id()));
    }

    @PostMapping("/order/{orderId}/accept")
    @PreAuthorize("hasRole('owner')")
    public ResponseEntity<Void> acceptOrder(@PathVariable UUID orderId) {
        AcceptOrderCommand command = new AcceptOrderCommand(new OrderId(orderId));
        acceptOrderUseCase.acceptOrder(command);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/order/{orderId}/reject")
    @PreAuthorize("hasRole('owner')")
    public ResponseEntity<Void> rejectOrder(
            @PathVariable UUID orderId,
            @RequestBody RejectOrderRequest request) {
        RejectOrderCommand command = new RejectOrderCommand(
                new OrderId(orderId),
                request.rejectionReason()
        );
        rejectOrderUseCase.rejectOrder(command);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/order/{orderId}/ready")
    @PreAuthorize("hasRole('owner')")
    public ResponseEntity<Void> markOrderReady(@PathVariable UUID orderId) {
        MarkOrderReadyCommand command = new MarkOrderReadyCommand(new OrderId(orderId));
        markOrderReadyUseCase.markOrderReady(command);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/order/{orderId}")
    @PreAuthorize("hasRole('owner') or hasRole('customer')")
    public ResponseEntity<Void> deleteOrder(@PathVariable UUID orderId) {
        DeleteOrderCommand command = new DeleteOrderCommand(new OrderId(orderId));
        deleteOrderUseCase.deleteOrder(command);
        return ResponseEntity.noContent().build();
    }


    public record CreateOrderRequest(UUID restaurantId, UUID customerId) {
    }

    public record OrderCreatedResponse(UUID orderId) {
    }

    public record RejectOrderRequest(String rejectionReason) {
    }


}
