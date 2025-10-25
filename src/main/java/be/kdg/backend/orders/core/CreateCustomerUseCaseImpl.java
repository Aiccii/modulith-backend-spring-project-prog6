package be.kdg.backend.orders.core;

import be.kdg.backend.orders.domain.Customer;
import be.kdg.backend.orders.domain.CustomerId;
import be.kdg.backend.orders.domain.CustomerType;
import be.kdg.backend.orders.ports.in.CreateCustomerCommand;
import be.kdg.backend.orders.ports.in.CreateCustomerUseCase;
import be.kdg.backend.orders.ports.out.SaveCustomerPort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class CreateCustomerUseCaseImpl implements CreateCustomerUseCase {

    private final SaveCustomerPort saveCustomerPort;

    public CreateCustomerUseCaseImpl(SaveCustomerPort saveCustomerPort) {
        this.saveCustomerPort = saveCustomerPort;
    }

    @Override
    @Transactional
    public CustomerId createCustomer(CreateCustomerCommand command) {
        CustomerId customerId = new CustomerId(UUID.randomUUID());

        Customer customer;
        if (command.customerType() == CustomerType.GUEST) {
            // Guest customer without password
            customer = new Customer(
                    customerId,
                    command.firstName(),
                    command.lastName(),
                    command.email(),
                    command.address()
            );
        } else {
            // Registered customer with password
            customer = new Customer(
                    customerId,
                    command.firstName(),
                    command.lastName(),
                    command.email(),
                    command.password(),
                    command.address()
            );
        }

        saveCustomerPort.saveCustomer(customer);
        return customerId;
    }
}
