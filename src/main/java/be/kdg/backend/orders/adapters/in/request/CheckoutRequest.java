package be.kdg.backend.orders.adapters.in.request;

public record CheckoutRequest(
        String firstName,
        String lastName,
        String email,
        AddressRequest address
) {}
