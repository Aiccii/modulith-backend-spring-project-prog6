package be.kdg.backend.orders.ports.in.customers;

import be.kdg.backend.orders.domain.CustomerId;

public interface CreateCustomerUseCase {
    CustomerId createCustomer(CreateCustomerCommand command);
}
