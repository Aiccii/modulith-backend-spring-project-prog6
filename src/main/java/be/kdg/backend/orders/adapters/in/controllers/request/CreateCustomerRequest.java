package be.kdg.backend.orders.adapters.in.controllers.request;

import be.kdg.backend.orders.domain.CustomerType;

public record CreateCustomerRequest(String firstName,
                                    String lastName,
                                    String email,
                                    String password,
                                    String streetName,
                                    String houseNumber,
                                    String postalCode,
                                    String city,
                                    String country,
                                    CustomerType customerType) {
}
