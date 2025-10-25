package be.kdg.backend.orders.domain;

public record Address(
        String streetName,
        String houseNumber,
        String postalCode,
        String city,
        String country
) {
}
