package be.kdg.backend.orders.ports.in;

import be.kdg.backend.orders.domain.CustomerId;

public record DeleteCustomerCommand(CustomerId customerId) {
}
