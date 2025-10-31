package be.kdg.backend.orders.core.basket;

import be.kdg.backend.orders.domain.Basket;
import be.kdg.backend.orders.ports.in.basket.RemoveItemFromBasketCommand;
import be.kdg.backend.orders.ports.in.basket.RemoveItemFromBasketUseCase;
import be.kdg.backend.orders.ports.out.basket.LoadBasketPort;
import be.kdg.backend.orders.ports.out.basket.SaveBasketPort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class RemoveItemFromBasketUseCaseImpl implements RemoveItemFromBasketUseCase {

    private final LoadBasketPort loadBasketPort;
    private final SaveBasketPort saveBasketPort;

    public RemoveItemFromBasketUseCaseImpl(LoadBasketPort loadBasketPort, SaveBasketPort saveBasketPort) {
        this.loadBasketPort = loadBasketPort;
        this.saveBasketPort = saveBasketPort;
    }

    @Override
    public Basket removeItem(RemoveItemFromBasketCommand command) {
        Basket basket = loadBasketPort.loadBySessionId(command.sessionId())
                .orElseThrow(() -> new IllegalArgumentException("Basket not found"));

        basket.removeItem(command.dishId());
        return saveBasketPort.save(basket);
    }
}
