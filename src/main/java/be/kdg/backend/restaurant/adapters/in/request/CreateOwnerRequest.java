package be.kdg.backend.restaurant.adapters.in.request;

public record CreateOwnerRequest(String email,
                                 String firstName,
                                 String lastName,
                                 String password) {
}
