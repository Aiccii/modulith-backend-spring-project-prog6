package be.kdg.backend.orders.domain;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

// Basket aggregate root
public class Basket {
    private BasketId id;
    private UUID restaurantId;
    private String sessionId; // For guest users
    private CustomerId customerId; // For registered users (optional)
    private List<BasketItem> items;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // Constructor for new basket
    public Basket(UUID restaurantId, String sessionId) {
        this.id = BasketId.create();
        this.restaurantId = restaurantId;
        this.sessionId = sessionId;
        this.customerId = null;
        this.items = new ArrayList<>();
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    // Constructor for basket with customer ID
    public Basket(UUID restaurantId, String sessionId, CustomerId customerId) {
        this.id = BasketId.create();
        this.restaurantId = restaurantId;
        this.sessionId = sessionId;
        this.customerId = customerId;
        this.items = new ArrayList<>();
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    // Constructor for restoring from persistence
    public Basket(BasketId id, UUID restaurantId, String sessionId, CustomerId customerId,
                  List<BasketItem> items, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.restaurantId = restaurantId;
        this.sessionId = sessionId;
        this.customerId = customerId;
        this.items = new ArrayList<>(items);
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    // Business methods
    public void addItem(BasketItem item) {
        validateRestaurant(item.dishId());

        // Check if item already exists, update quantity if it does
        Optional<BasketItem> existing = items.stream()
                .filter(i -> i.dishId().equals(item.dishId()))
                .findFirst();

        if (existing.isPresent()) {
            // Update quantity
            int newQuantity = existing.get().quantity() + item.quantity();
            items.remove(existing.get());
            items.add(existing.get().withQuantity(newQuantity));
        } else {
            // Add new item
            items.add(item);
        }

        this.updatedAt = LocalDateTime.now();
    }

    public void removeItem(UUID dishId) {
        items.removeIf(item -> item.dishId().equals(dishId));
        this.updatedAt = LocalDateTime.now();
    }

    public void updateItemQuantity(UUID dishId, int newQuantity) {
        if (newQuantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than zero");
        }

        Optional<BasketItem> existing = items.stream()
                .filter(i -> i.dishId().equals(dishId))
                .findFirst();

        if (existing.isEmpty()) {
            throw new IllegalArgumentException("Item not found in basket");
        }

        items.remove(existing.get());
        items.add(existing.get().withQuantity(newQuantity));
        this.updatedAt = LocalDateTime.now();
    }

    public void clear() {
        items.clear();
        this.updatedAt = LocalDateTime.now();
    }

    public BigDecimal getTotalPrice() {
        return items.stream()
                .map(BasketItem::getTotalPrice)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public int getTotalItemCount() {
        return items.stream()
                .mapToInt(BasketItem::quantity)
                .sum();
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    private void validateRestaurant(UUID dishId) {
        // In a full implementation, you would validate that the dish belongs to this restaurant
        // For now, we trust the caller
    }

    // Getters
    public BasketId getId() {
        return id;
    }

    public UUID getRestaurantId() {
        return restaurantId;
    }

    public String getSessionId() {
        return sessionId;
    }

    public CustomerId getCustomerId() {
        return customerId;
    }

    public List<BasketItem> getItems() {
        return new ArrayList<>(items); // Return copy to preserve encapsulation
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setCustomerId(CustomerId customerId) {
        this.customerId = customerId;
        this.updatedAt = LocalDateTime.now();
    }
}
