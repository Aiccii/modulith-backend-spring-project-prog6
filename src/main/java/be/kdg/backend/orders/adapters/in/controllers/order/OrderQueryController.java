package be.kdg.backend.orders.adapters.in.controllers.order;

import be.kdg.backend.orders.domain.Order;
import be.kdg.backend.orders.ports.out.order.LoadOrderByTrackingTokenPort;
import be.kdg.backend.orders.ports.out.order.LoadOrdersByRestaurantPort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
public class OrderQueryController {

    private final LoadOrderByTrackingTokenPort loadOrderByTrackingTokenPort;
    private final LoadOrdersByRestaurantPort loadOrdersByRestaurantPort;

    public OrderQueryController(LoadOrderByTrackingTokenPort loadOrderByTrackingTokenPort,
                                LoadOrdersByRestaurantPort loadOrdersByRestaurantPort) {
        this.loadOrderByTrackingTokenPort = loadOrderByTrackingTokenPort;
        this.loadOrdersByRestaurantPort = loadOrdersByRestaurantPort;
    }

    @GetMapping("/orders/track/{trackingToken}")
    public ResponseEntity<OrderTrackingResponse> trackOrder(@PathVariable String trackingToken) {
        Order order = loadOrderByTrackingTokenPort.loadByTrackingToken(trackingToken)
                .orElseThrow(() -> new IllegalArgumentException("Order not found with tracking token: " + trackingToken));

        return ResponseEntity.ok(new OrderTrackingResponse(
                order.getId().id(),
                order.getRestaurantId(),
                order.getStatus().name(),
                order.getRejectionReason(),
                order.getCreatedAt(),
                order.getUpdatedAt()
        ));
    }

    @GetMapping("/restaurants/{restaurantId}/orders")
    public ResponseEntity<List<OrderResponse>> getOrdersByRestaurant(@PathVariable UUID restaurantId) {
        // safe endpoint
        List<Order> orders = loadOrdersByRestaurantPort.loadByRestaurantId(restaurantId);

        List<OrderResponse> response = orders.stream()
                .map(order -> new OrderResponse(
                        order.getId().id(),
                        order.getRestaurantId(),
                        order.getCustomerId().id(),
                        order.getStatus().name(),
                        order.getRejectionReason(),
                        order.getTrackingToken(),
                        order.getCreatedAt(),
                        order.getUpdatedAt()
                ))
                .collect(Collectors.toList());

        return ResponseEntity.ok(response);
    }

    public record OrderTrackingResponse(
            UUID orderId,
            UUID restaurantId,
            String status,
            String rejectionReason,
            LocalDateTime createdAt,
            LocalDateTime updatedAt
    ) {}

    public record OrderResponse(
            UUID orderId,
            UUID restaurantId,
            UUID customerId,
            String status,
            String rejectionReason,
            String trackingToken,
            LocalDateTime createdAt,
            LocalDateTime updatedAt
    ) {}
}
