package be.kdg.backend.orders.ports.out;

import be.kdg.backend.orders.domain.Customer;

public interface SaveCustomerPort {
    void saveCustomer(Customer customer);
}
