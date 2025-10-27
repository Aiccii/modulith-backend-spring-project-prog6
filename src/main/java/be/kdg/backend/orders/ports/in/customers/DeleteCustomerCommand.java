package be.kdg.backend.orders.ports.in.customers;

import be.kdg.backend.orders.domain.CustomerId;

public record DeleteCustomerCommand(CustomerId customerId) {
}
