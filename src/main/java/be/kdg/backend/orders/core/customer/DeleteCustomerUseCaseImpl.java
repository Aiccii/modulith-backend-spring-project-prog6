package be.kdg.backend.orders.core.customer;

import be.kdg.backend.orders.ports.in.customers.DeleteCustomerCommand;
import be.kdg.backend.orders.ports.in.customers.DeleteCustomerUseCase;
import be.kdg.backend.orders.ports.out.customer.DeleteCustomerPort;
import be.kdg.backend.orders.ports.out.customer.LoadCustomerPort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class DeleteCustomerUseCaseImpl implements DeleteCustomerUseCase {

    private final LoadCustomerPort loadCustomerPort;
    private final DeleteCustomerPort deleteCustomerPort;

    public DeleteCustomerUseCaseImpl(LoadCustomerPort loadCustomerPort, DeleteCustomerPort deleteCustomerPort) {
        this.loadCustomerPort = loadCustomerPort;
        this.deleteCustomerPort = deleteCustomerPort;
    }

    @Override
    @Transactional
    public void deleteCustomer(DeleteCustomerCommand command) {
        // Verify customer exists before deleting
        loadCustomerPort.loadCustomer(command.customerId())
                .orElseThrow(() -> new IllegalArgumentException("Customer not found: " + command.customerId()));

        deleteCustomerPort.deleteCustomer(command.customerId());
    }
}
