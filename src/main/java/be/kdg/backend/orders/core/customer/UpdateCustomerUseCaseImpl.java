package be.kdg.backend.orders.core.customer;

import be.kdg.backend.orders.domain.Customer;
import be.kdg.backend.orders.ports.in.customers.UpdateCustomerCommand;
import be.kdg.backend.orders.ports.in.customers.UpdateCustomerUseCase;
import be.kdg.backend.orders.ports.out.customer.LoadCustomerPort;
import be.kdg.backend.orders.ports.out.customer.SaveCustomerPort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UpdateCustomerUseCaseImpl implements UpdateCustomerUseCase {

    private final LoadCustomerPort loadCustomerPort;
    private final SaveCustomerPort saveCustomerPort;

    public UpdateCustomerUseCaseImpl(LoadCustomerPort loadCustomerPort, SaveCustomerPort saveCustomerPort) {
        this.loadCustomerPort = loadCustomerPort;
        this.saveCustomerPort = saveCustomerPort;
    }

    @Override
    @Transactional
    public void updateCustomer(UpdateCustomerCommand command) {
        Customer customer = loadCustomerPort.loadCustomer(command.customerId())
                .orElseThrow(() -> new IllegalArgumentException("Customer not found: " + command.customerId()));

        // Update profile information
        customer.updateProfile(command.firstName(), command.lastName(), command.email());

        // Update address if provided
        if (command.address() != null) {
            customer.updateAddress(command.address());
        }

        // Update password if provided
        if (command.password() != null && !command.password().trim().isEmpty()) {
            customer.updatePassword(command.password());
        }

        saveCustomerPort.saveCustomer(customer);
    }
}
