package be.kdg.backend.orders.core;

import be.kdg.backend.orders.ports.in.DeleteCustomerCommand;
import be.kdg.backend.orders.ports.in.DeleteCustomerUseCase;
import be.kdg.backend.orders.ports.out.DeleteCustomerPort;
import be.kdg.backend.orders.ports.out.LoadCustomerPort;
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
