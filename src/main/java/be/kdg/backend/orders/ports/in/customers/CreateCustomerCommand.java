package be.kdg.backend.orders.ports.in.customers;

import be.kdg.backend.orders.domain.Address;
import be.kdg.backend.orders.domain.CustomerType;

public record CreateCustomerCommand(
        String firstName,
        String lastName,
        String email,
        String password,
        Address address,
        CustomerType customerType
) {
}
