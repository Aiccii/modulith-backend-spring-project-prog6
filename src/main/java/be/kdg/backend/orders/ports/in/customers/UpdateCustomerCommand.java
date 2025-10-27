package be.kdg.backend.orders.ports.in.customers;

import be.kdg.backend.orders.domain.Address;
import be.kdg.backend.orders.domain.CustomerId;

public record UpdateCustomerCommand(
        CustomerId customerId,
        String firstName,
        String lastName,
        String email,
        Address address,
        String password
) {
}
