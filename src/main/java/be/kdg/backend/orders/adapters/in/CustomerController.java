package be.kdg.backend.orders.adapters.in;

import be.kdg.backend.orders.domain.Address;
import be.kdg.backend.orders.domain.CustomerId;
import be.kdg.backend.orders.domain.CustomerType;
import be.kdg.backend.orders.ports.in.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    private final CreateCustomerUseCase createCustomerUseCase;
    private final UpdateCustomerUseCase updateCustomerUseCase;
    private final DeleteCustomerUseCase deleteCustomerUseCase;

    public CustomerController(CreateCustomerUseCase createCustomerUseCase,
                              UpdateCustomerUseCase updateCustomerUseCase,
                              DeleteCustomerUseCase deleteCustomerUseCase) {
        this.createCustomerUseCase = createCustomerUseCase;
        this.updateCustomerUseCase = updateCustomerUseCase;
        this.deleteCustomerUseCase = deleteCustomerUseCase;
    }

    @PostMapping
    public ResponseEntity<CustomerCreatedResponse> createCustomer(@RequestBody CreateCustomerRequest request) {
        Address address = new Address(
                request.streetName(),
                request.houseNumber(),
                request.postalCode(),
                request.city(),
                request.country()
        );

        CreateCustomerCommand command = new CreateCustomerCommand(
                request.firstName(),
                request.lastName(),
                request.email(),
                request.password(),
                address,
                request.customerType() != null ? request.customerType() : CustomerType.REGISTERED
        );

        CustomerId customerId = createCustomerUseCase.createCustomer(command);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new CustomerCreatedResponse(customerId.id()));
    }

    @PutMapping("/{customerId}")
    public ResponseEntity<Void> updateCustomer(
            @PathVariable UUID customerId,
            @RequestBody UpdateCustomerRequest request) {

        Address address = null;
        if (request.streetName() != null) {
            address = new Address(
                    request.streetName(),
                    request.houseNumber(),
                    request.postalCode(),
                    request.city(),
                    request.country()
            );
        }

        UpdateCustomerCommand command = new UpdateCustomerCommand(
                new CustomerId(customerId),
                request.firstName(),
                request.lastName(),
                request.email(),
                address,
                request.password()
        );

        updateCustomerUseCase.updateCustomer(command);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{customerId}")
    public ResponseEntity<Void> deleteCustomer(@PathVariable UUID customerId) {
        DeleteCustomerCommand command = new DeleteCustomerCommand(new CustomerId(customerId));
        deleteCustomerUseCase.deleteCustomer(command);
        return ResponseEntity.noContent().build();
    }

    public record CreateCustomerRequest(
            String firstName,
            String lastName,
            String email,
            String password,
            String streetName,
            String houseNumber,
            String postalCode,
            String city,
            String country,
            CustomerType customerType
    ) {
    }

    public record UpdateCustomerRequest(
            String firstName,
            String lastName,
            String email,
            String password,
            String streetName,
            String houseNumber,
            String postalCode,
            String city,
            String country
    ) {
    }

    public record CustomerCreatedResponse(UUID customerId) {
    }
}
