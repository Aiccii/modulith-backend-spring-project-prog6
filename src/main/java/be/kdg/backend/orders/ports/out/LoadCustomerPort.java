package be.kdg.backend.orders.ports.out;

import be.kdg.backend.orders.domain.Customer;
import be.kdg.backend.orders.domain.CustomerId;

import java.util.Optional;

public interface LoadCustomerPort {
    Optional<Customer> loadCustomer(CustomerId customerId);
}
