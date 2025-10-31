package be.kdg.backend.orders.adapters.in.request;

public record AddressRequest(
        String streetName,
        String houseNumber,
        String postalCode,
        String city,
        String country
) {}
