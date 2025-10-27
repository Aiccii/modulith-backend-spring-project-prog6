package be.kdg.backend.orders.adapters.out.customer;

import be.kdg.backend.orders.domain.Address;
import be.kdg.backend.orders.domain.Customer;
import be.kdg.backend.orders.domain.CustomerId;
import be.kdg.backend.orders.domain.CustomerType;
import jakarta.persistence.*;

import java.util.UUID;

@Entity
@Table(name = "customer", schema = "kdg_orders")
public class CustomerJpaEntity {

    @Id
    private UUID id;

    @Column(nullable = false)
    private String firstName;

    @Column(nullable = false)
    private String lastName;

    @Column(unique = true, nullable = false)
    private String email;

    @Column(nullable = true)
    private String password;

    @Column(nullable = false)
    private String streetName;

    @Column(nullable = false)
    private String houseNumber;

    @Column(nullable = false)
    private String postalCode;

    @Column(nullable = false)
    private String city;

    @Column(nullable = false)
    private String country;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private CustomerType customerType;

    // Default constructor for JPA
    public CustomerJpaEntity() {
    }

    // Constructor from domain
    public CustomerJpaEntity(Customer customer) {
        this.id = customer.getId().id();
        this.firstName = customer.getFirstName();
        this.lastName = customer.getLastName();
        this.email = customer.getEmail();
        this.password = customer.getPassword();
        this.streetName = customer.getAddress().streetName();
        this.houseNumber = customer.getAddress().houseNumber();
        this.postalCode = customer.getAddress().postalCode();
        this.city = customer.getAddress().city();
        this.country = customer.getAddress().country();
        this.customerType = customer.getCustomerType();
    }

    // Convert to domain
    public Customer toDomain() {
        Address address = new Address(
                this.streetName,
                this.houseNumber,
                this.postalCode,
                this.city,
                this.country
        );

        return new Customer(
                new CustomerId(this.id),
                this.firstName,
                this.lastName,
                this.email,
                this.password,
                address,
                this.customerType
        );
    }

    // Getters and setters
    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getStreetName() {
        return streetName;
    }

    public void setStreetName(String streetName) {
        this.streetName = streetName;
    }

    public String getHouseNumber() {
        return houseNumber;
    }

    public void setHouseNumber(String houseNumber) {
        this.houseNumber = houseNumber;
    }

    public String getPostalCode() {
        return postalCode;
    }

    public void setPostalCode(String postalCode) {
        this.postalCode = postalCode;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public CustomerType getCustomerType() {
        return customerType;
    }

    public void setCustomerType(CustomerType customerType) {
        this.customerType = customerType;
    }
}
