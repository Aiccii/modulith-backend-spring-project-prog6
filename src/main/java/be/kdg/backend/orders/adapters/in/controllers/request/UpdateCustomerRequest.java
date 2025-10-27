package be.kdg.backend.orders.adapters.in.controllers.request;

public record UpdateCustomerRequest(String firstName,
                                    String lastName,
                                    String email,
                                    String password,
                                    String streetName,
                                    String houseNumber,
                                    String postalCode,
                                    String city,
                                    String country) {
}
