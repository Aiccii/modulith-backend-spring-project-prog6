package be.kdg.backend.orders.adapters.in.controllers.basket;

import be.kdg.backend.orders.adapters.in.request.AddItemRequest;
import be.kdg.backend.orders.adapters.in.request.CheckoutRequest;
import be.kdg.backend.orders.adapters.in.response.BasketDto;
import be.kdg.backend.orders.domain.Address;
import be.kdg.backend.orders.domain.Basket;
import be.kdg.backend.orders.domain.OrderId;
import be.kdg.backend.orders.ports.in.basket.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/basket")
public class BasketController {

    private final AddItemToBasketUseCase addItemUseCase;
    private final RemoveItemFromBasketUseCase removeItemUseCase;
    private final GetBasketUseCase getBasketUseCase;
    private final ClearBasketUseCase clearBasketUseCase;
    private final CheckoutUseCase checkoutUseCase;

    public BasketController(AddItemToBasketUseCase addItemUseCase,
                           RemoveItemFromBasketUseCase removeItemUseCase,
                           GetBasketUseCase getBasketUseCase,
                           ClearBasketUseCase clearBasketUseCase,
                           CheckoutUseCase checkoutUseCase) {
        this.addItemUseCase = addItemUseCase;
        this.removeItemUseCase = removeItemUseCase;
        this.getBasketUseCase = getBasketUseCase;
        this.clearBasketUseCase = clearBasketUseCase;
        this.checkoutUseCase = checkoutUseCase;
    }

    @PostMapping("/{restaurantId}/items")
    public ResponseEntity<BasketDto> addItem(
            @PathVariable UUID restaurantId,
            @RequestBody AddItemRequest request) {

        AddItemToBasketCommand command = new AddItemToBasketCommand(
                restaurantId.toString(),
                restaurantId,
                request.dishId(),
                request.dishName(),
                request.pricePerItem(),
                request.quantity()
        );

        Basket basket = addItemUseCase.addItem(command);
        return ResponseEntity.ok(BasketDto.fromDomain(basket));
    }

    @DeleteMapping("/{restaurantId}/items/{dishId}")
    public ResponseEntity<BasketDto> removeItem(
            @PathVariable UUID restaurantId,
            @PathVariable UUID dishId) {

        RemoveItemFromBasketCommand command = new RemoveItemFromBasketCommand(
                restaurantId.toString(),
                dishId
        );
        Basket basket = removeItemUseCase.removeItem(command);
        return ResponseEntity.ok(BasketDto.fromDomain(basket));
    }

    @GetMapping("/{restaurantId}")
    public ResponseEntity<BasketDto> getBasket(@PathVariable UUID restaurantId) {
        return getBasketUseCase.getBasket(new GetBasketQuery(restaurantId.toString()))
                .map(basket -> ResponseEntity.ok(BasketDto.fromDomain(basket)))
                .orElse(ResponseEntity.ok(null));
    }

    @DeleteMapping("/{restaurantId}")
    public ResponseEntity<Void> clearBasket(@PathVariable UUID restaurantId) {
        clearBasketUseCase.clearBasket(new ClearBasketCommand(restaurantId.toString()));
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{restaurantId}/checkout")
    public ResponseEntity<OrderCheckoutResponse> checkout(
            @PathVariable UUID restaurantId,
            @RequestBody CheckoutRequest request) {

        Address address = new Address(
                request.address().streetName(),
                request.address().houseNumber(),
                request.address().postalCode(),
                request.address().city(),
                request.address().country()
        );

        CheckoutCommand command = new CheckoutCommand(
                restaurantId.toString(),
                request.firstName(),
                request.lastName(),
                request.email(),
                address
        );

        OrderId orderId = checkoutUseCase.checkout(command);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new OrderCheckoutResponse(orderId.id()));
    }

    private record OrderCheckoutResponse(UUID orderId) {}
}
