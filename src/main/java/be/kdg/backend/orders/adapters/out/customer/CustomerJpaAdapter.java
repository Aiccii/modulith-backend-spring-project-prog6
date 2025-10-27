package be.kdg.backend.orders.adapters.out.customer;

import be.kdg.backend.orders.domain.Customer;
import be.kdg.backend.orders.domain.CustomerId;
import be.kdg.backend.orders.ports.out.customer.DeleteCustomerPort;
import be.kdg.backend.orders.ports.out.customer.LoadCustomerPort;
import be.kdg.backend.orders.ports.out.customer.SaveCustomerPort;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class CustomerJpaAdapter implements LoadCustomerPort, SaveCustomerPort, DeleteCustomerPort {

    private final CustomerJpaRepository customerJpaRepository;

    public CustomerJpaAdapter(CustomerJpaRepository customerJpaRepository) {
        this.customerJpaRepository = customerJpaRepository;
    }

    @Override
    public Optional<Customer> loadCustomer(CustomerId customerId) {
        return customerJpaRepository.findById(customerId.id())
                .map(CustomerJpaEntity::toDomain);
    }

    @Override
    public void saveCustomer(Customer customer) {
        CustomerJpaEntity entity = new CustomerJpaEntity(customer);
        customerJpaRepository.save(entity);
    }

    @Override
    public void deleteCustomer(CustomerId customerId) {
        customerJpaRepository.deleteById(customerId.id());
    }
}
