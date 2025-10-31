package be.kdg.backend.orders.adapters.in.response;

import be.kdg.backend.orders.domain.Basket;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

public record BasketDto(
        UUID basketId,
        UUID restaurantId,
        List<BasketItemDto> items,
        BigDecimal totalPrice,
        int totalItems
) {
    public static BasketDto fromDomain(Basket basket) {
        List<BasketItemDto> items = basket.getItems().stream()
                .map(item -> new BasketItemDto(
                        item.dishId(),
                        item.dishName(),
                        item.pricePerItem(),
                        item.quantity(),
                        item.getTotalPrice()
                ))
                .collect(Collectors.toList());

        return new BasketDto(
                basket.getId().uuid(),
                basket.getRestaurantId(),
                items,
                basket.getTotalPrice(),
                basket.getTotalItemCount()
        );
    }
}
