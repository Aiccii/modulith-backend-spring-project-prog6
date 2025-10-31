package be.kdg.backend.orders.core.basket;

import be.kdg.backend.orders.ports.in.basket.ClearBasketCommand;
import be.kdg.backend.orders.ports.in.basket.ClearBasketUseCase;
import be.kdg.backend.orders.ports.out.basket.DeleteBasketPort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class ClearBasketUseCaseImpl implements ClearBasketUseCase {

    private final DeleteBasketPort deleteBasketPort;

    public ClearBasketUseCaseImpl(DeleteBasketPort deleteBasketPort) {
        this.deleteBasketPort = deleteBasketPort;
    }

    @Override
    public void clearBasket(ClearBasketCommand command) {
        deleteBasketPort.deleteBySessionId(command.sessionId());
    }
}
