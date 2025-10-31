package be.kdg.backend.orders.core.basket;

import be.kdg.backend.orders.domain.*;
import be.kdg.backend.orders.ports.in.basket.CheckoutCommand;
import be.kdg.backend.orders.ports.in.basket.CheckoutUseCase;
import be.kdg.backend.orders.ports.in.customers.CreateCustomerCommand;
import be.kdg.backend.orders.ports.in.customers.CreateCustomerUseCase;
import be.kdg.backend.orders.ports.in.order.CreateOrderCommand;
import be.kdg.backend.orders.ports.in.order.CreateOrderUseCase;
import be.kdg.backend.orders.ports.out.basket.DeleteBasketPort;
import be.kdg.backend.orders.ports.out.basket.LoadBasketPort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.Optional;

@Service
public class CheckoutUseCaseImpl implements CheckoutUseCase {

    private final LoadBasketPort loadBasketPort;
    private final DeleteBasketPort deleteBasketPort;
    private final CreateCustomerUseCase createCustomerUseCase;
    private final CreateOrderUseCase createOrderUseCase;

    public CheckoutUseCaseImpl(LoadBasketPort loadBasketPort,
                               DeleteBasketPort deleteBasketPort,
                               CreateCustomerUseCase createCustomerUseCase,
                               CreateOrderUseCase createOrderUseCase) {
        this.loadBasketPort = loadBasketPort;
        this.deleteBasketPort = deleteBasketPort;
        this.createCustomerUseCase = createCustomerUseCase;
        this.createOrderUseCase = createOrderUseCase;
    }

    @Override
    @Transactional
    public OrderId checkout(CheckoutCommand command) {
        // 1 Get basket by session
        Optional<Basket> basketOpt = loadBasketPort.loadBySessionId(command.sessionId());
        if (basketOpt.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "No basket found for this session");
        }

        Basket basket = basketOpt.get();

        // 2 Validate basket is not empty
        if (basket.getItems().isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Cannot checkout with empty basket");
        }

        // 3 Create guest customer
        CreateCustomerCommand customerCommand = new CreateCustomerCommand(
                command.firstName(),
                command.lastName(),
                command.email(),
                null, // No password for guest
                command.address(),
                CustomerType.GUEST
        );
        CustomerId customerId = createCustomerUseCase.createCustomer(customerCommand);

        // 4 Create order
        CreateOrderCommand orderCommand = new CreateOrderCommand(
                basket.getRestaurantId(),
                customerId.id()
        );
        OrderId orderId = createOrderUseCase.createOrder(orderCommand);

        // 5 Clear basket
        deleteBasketPort.deleteBySessionId(command.sessionId());

        return orderId;
    }
}
