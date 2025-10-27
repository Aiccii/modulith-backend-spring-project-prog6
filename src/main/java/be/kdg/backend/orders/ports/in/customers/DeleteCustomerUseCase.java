package be.kdg.backend.orders.ports.in.customers;

public interface DeleteCustomerUseCase {
    void deleteCustomer(DeleteCustomerCommand command);
}
