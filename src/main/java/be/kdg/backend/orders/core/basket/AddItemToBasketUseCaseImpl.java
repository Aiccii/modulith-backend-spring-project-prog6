package be.kdg.backend.orders.core.basket;

import be.kdg.backend.orders.domain.Basket;
import be.kdg.backend.orders.domain.BasketItem;
import be.kdg.backend.orders.ports.in.basket.AddItemToBasketCommand;
import be.kdg.backend.orders.ports.in.basket.AddItemToBasketUseCase;
import be.kdg.backend.orders.ports.out.basket.LoadBasketPort;
import be.kdg.backend.orders.ports.out.basket.SaveBasketPort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class AddItemToBasketUseCaseImpl implements AddItemToBasketUseCase {

    private final LoadBasketPort loadBasketPort;
    private final SaveBasketPort saveBasketPort;

    public AddItemToBasketUseCaseImpl(LoadBasketPort loadBasketPort, SaveBasketPort saveBasketPort) {
        this.loadBasketPort = loadBasketPort;
        this.saveBasketPort = saveBasketPort;
    }

    @Override
    public Basket addItem(AddItemToBasketCommand command) {
        Basket basket = loadBasketPort.loadBySessionId(command.sessionId())
                .orElseGet(() -> new Basket(command.restaurantId(), command.sessionId()));

        if (!basket.getRestaurantId().equals(command.restaurantId())) {
            throw new IllegalArgumentException(
                "Cannot add items from different restaurants. Please clear your basket first.");
        }

        BasketItem item = new BasketItem(
                command.dishId(),
                command.dishName(),
                command.pricePerItem(),
                command.quantity()
        );

        basket.addItem(item);
        return saveBasketPort.save(basket);
    }
}
