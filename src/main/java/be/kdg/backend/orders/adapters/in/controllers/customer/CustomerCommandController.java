package be.kdg.backend.orders.adapters.in.controllers.customer;

import be.kdg.backend.orders.adapters.in.controllers.request.CreateCustomerRequest;
import be.kdg.backend.orders.adapters.in.controllers.request.UpdateCustomerRequest;
import be.kdg.backend.orders.adapters.in.controllers.response.CustomerCreatedResponse;
import be.kdg.backend.orders.domain.Address;
import be.kdg.backend.orders.domain.CustomerId;
import be.kdg.backend.orders.domain.CustomerType;
import be.kdg.backend.orders.ports.in.customers.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
public class CustomerCommandController {


    private final CreateCustomerUseCase createCustomerUseCase;
    private final UpdateCustomerUseCase updateCustomerUseCase;
    private final DeleteCustomerUseCase deleteCustomerUseCase;

    public CustomerCommandController(CreateCustomerUseCase createCustomerUseCase, UpdateCustomerUseCase updateCustomerUseCase, DeleteCustomerUseCase deleteCustomerUseCase) {
        this.createCustomerUseCase = createCustomerUseCase;
        this.updateCustomerUseCase = updateCustomerUseCase;
        this.deleteCustomerUseCase = deleteCustomerUseCase;
    }


    @PostMapping("/customer")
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

    @PutMapping("/customer/{customerId}")
    public ResponseEntity<Void> updateCustomer(
            @PathVariable UUID customerId,
            @RequestBody UpdateCustomerRequest request,
            @AuthenticationPrincipal Jwt jwt) {

        // Extract customer ID from JWT token to verify ownership
        String customerIdFromToken = jwt.getClaimAsString("sub");
        UUID authenticatedCustomerId = UUID.fromString(customerIdFromToken);

        // Verify that the customer is updating their own profile
        if (!customerId.equals(authenticatedCustomerId)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }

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

    @DeleteMapping("/customer/{customerId}")
    public ResponseEntity<Void> deleteCustomer(
            @PathVariable UUID customerId,
            @AuthenticationPrincipal Jwt jwt) {

        // Extract customer ID from JWT token to verify ownership
        String customerIdFromToken = jwt.getClaimAsString("sub");
        UUID authenticatedCustomerId = UUID.fromString(customerIdFromToken);

        // Verify that the customer is deleting their own account
        if (!customerId.equals(authenticatedCustomerId)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }

        DeleteCustomerCommand command = new DeleteCustomerCommand(new CustomerId(customerId));
        deleteCustomerUseCase.deleteCustomer(command);
        return ResponseEntity.noContent().build();
    }


}
