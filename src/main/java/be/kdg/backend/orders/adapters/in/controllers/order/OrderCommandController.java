package be.kdg.backend.orders.adapters.in.controllers.order;

import be.kdg.backend.orders.domain.CustomerId;
import be.kdg.backend.orders.domain.Order;
import be.kdg.backend.orders.domain.OrderId;
import be.kdg.backend.orders.ports.in.order.*;
import be.kdg.backend.orders.ports.out.order.LoadOrderPort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
public class OrderCommandController {


    private final CreateOrderUseCase createOrderUseCase;
    private final AcceptOrderUseCase acceptOrderUseCase;
    private final RejectOrderUseCase rejectOrderUseCase;
    private final MarkOrderReadyUseCase markOrderReadyUseCase;
    private final DeleteOrderUseCase deleteOrderUseCase;
    private final LoadOrderPort loadOrderPort;

    public OrderCommandController(CreateOrderUseCase createOrderUseCase,
                                     AcceptOrderUseCase acceptOrderUseCase,
                                     RejectOrderUseCase rejectOrderUseCase,
                                     MarkOrderReadyUseCase markOrderReadyUseCase,
                                     DeleteOrderUseCase deleteOrderUseCase,
                                     LoadOrderPort loadOrderPort) {
        this.createOrderUseCase = createOrderUseCase;
        this.acceptOrderUseCase = acceptOrderUseCase;
        this.rejectOrderUseCase = rejectOrderUseCase;
        this.markOrderReadyUseCase = markOrderReadyUseCase;
        this.deleteOrderUseCase = deleteOrderUseCase;
        this.loadOrderPort = loadOrderPort;
    }


    @PostMapping("/create-order")
    public ResponseEntity<OrderCreatedResponse> createOrder(
            @RequestBody CreateOrderRequest request,
            @AuthenticationPrincipal Jwt jwt) {

        // Extract customer ID from JWT token's "sub" (subject) claim
        // The "sub" claim contains the unique user identifier from Keycloak
        String customerIdFromToken = jwt.getClaimAsString("sub");
        UUID customerId = UUID.fromString(customerIdFromToken);

        CreateOrderCommand command = new CreateOrderCommand(request.restaurantId(), customerId);
        OrderId orderId = createOrderUseCase.createOrder(command);

        // Load the order to get tracking token
        Order order = loadOrderPort.loadOrder(orderId)
                .orElseThrow(() -> new IllegalStateException("Order not found after creation"));
        String trackingUrl = "/api/orders/track/" + order.getTrackingToken();

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new OrderCreatedResponse(orderId.id(), order.getTrackingToken(), trackingUrl));
    }

    @PostMapping("/order/{orderId}/accept")
    public ResponseEntity<Void> acceptOrder(@PathVariable UUID orderId) {
        AcceptOrderCommand command = new AcceptOrderCommand(new OrderId(orderId));
        acceptOrderUseCase.acceptOrder(command);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/order/{orderId}/reject")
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
    public ResponseEntity<Void> markOrderReady(@PathVariable UUID orderId) {
        MarkOrderReadyCommand command = new MarkOrderReadyCommand(new OrderId(orderId));
        markOrderReadyUseCase.markOrderReady(command);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/order/{orderId}")
    public ResponseEntity<Void> deleteOrder(@PathVariable UUID orderId) {
        DeleteOrderCommand command = new DeleteOrderCommand(new OrderId(orderId));
        deleteOrderUseCase.deleteOrder(command);
        return ResponseEntity.noContent().build();
    }


    /**
     * Request to create a new order.
     * Note: customerId is NOT included in this request - it is extracted from the JWT token
     * in the controller to ensure the authenticated user is the customer.
     */
    public record CreateOrderRequest(UUID restaurantId) {
    }

    public record OrderCreatedResponse(UUID orderId, String trackingToken, String trackingUrl) {
    }

    public record RejectOrderRequest(String rejectionReason) {
    }


}
