package be.kdg.backend.customer.adapters.out;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.util.UUID;

@Entity
@Table
public class CustomerJpaEntity {

    @Id
    private UUID id;

    private String firstName;

    private String lastName;

    @Column(unique = true)
    private String email;

    @Column(nullable = true)
    private String password;

    private String streetName;

    private String houseNumber;

    private String postalCode;

    private String city;

    private String country;







}
