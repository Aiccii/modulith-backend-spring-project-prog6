package be.kdg.backend.orders.domain;

import java.math.BigDecimal;
import java.util.UUID;

// value object
public record BasketItem(
        UUID dishId,
        String dishName,
        BigDecimal pricePerItem,
        int quantity
) {
    public BasketItem {
        if (dishId == null) {
            throw new IllegalArgumentException("Dish ID cannot be null");
        }
        if (dishName == null || dishName.trim().isEmpty()) {
            throw new IllegalArgumentException("Dish name cannot be empty");
        }
        if (pricePerItem == null || pricePerItem.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Price must be greater than zero");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than zero");
        }
    }

    public BigDecimal getTotalPrice() {
        return pricePerItem.multiply(BigDecimal.valueOf(quantity));
    }

    public BasketItem withQuantity(int newQuantity) {
        return new BasketItem(dishId, dishName, pricePerItem, newQuantity);
    }
}
