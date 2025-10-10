package be.kdg.backend.orders.adapters.out;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Entity
@Getter
@Setter
@Table(name = "customer", schema = "kdg_orders")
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


    public CustomerJpaEntity() {
    }


    public CustomerJpaEntity(UUID id, String firstName, String lastName, String email, String password, String streetName, String houseNumber, String postalCode, String city, String country) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.password = password;
        this.streetName = streetName;
        this.houseNumber = houseNumber;
        this.postalCode = postalCode;
        this.city = city;
        this.country = country;
    }


    public CustomerJpaEntity(String firstName, String lastName, String email, String password, String streetName, String houseNumber, String postalCode, String city, String country) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.password = password;
        this.streetName = streetName;
        this.houseNumber = houseNumber;
        this.postalCode = postalCode;
        this.city = city;
        this.country = country;
    }


    public CustomerJpaEntity(UUID id, String firstName, String lastName, String email, String streetName, String houseNumber, String postalCode, String city, String country) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.streetName = streetName;
        this.houseNumber = houseNumber;
        this.postalCode = postalCode;
        this.city = city;
        this.country = country;
    }


    public CustomerJpaEntity(String firstName, String lastName, String email, String streetName, String houseNumber, String postalCode, String city, String country) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.streetName = streetName;
        this.houseNumber = houseNumber;
        this.postalCode = postalCode;
        this.city = city;
        this.country = country;
    }





}
