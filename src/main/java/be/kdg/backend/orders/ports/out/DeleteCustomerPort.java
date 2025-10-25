package be.kdg.backend.orders.ports.out;

import be.kdg.backend.orders.domain.CustomerId;

public interface DeleteCustomerPort {
    void deleteCustomer(CustomerId customerId);
}
