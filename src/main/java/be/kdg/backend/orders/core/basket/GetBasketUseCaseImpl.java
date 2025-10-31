package be.kdg.backend.orders.core.basket;

import be.kdg.backend.orders.domain.Basket;
import be.kdg.backend.orders.ports.in.basket.GetBasketQuery;
import be.kdg.backend.orders.ports.in.basket.GetBasketUseCase;
import be.kdg.backend.orders.ports.out.basket.LoadBasketPort;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class GetBasketUseCaseImpl implements GetBasketUseCase {

    private final LoadBasketPort loadBasketPort;

    public GetBasketUseCaseImpl(LoadBasketPort loadBasketPort) {
        this.loadBasketPort = loadBasketPort;
    }

    @Override
    public Optional<Basket> getBasket(GetBasketQuery query) {
        return loadBasketPort.loadBySessionId(query.sessionId());
    }
}
