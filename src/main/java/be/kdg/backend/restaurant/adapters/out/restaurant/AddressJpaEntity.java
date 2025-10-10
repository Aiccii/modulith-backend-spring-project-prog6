package be.kdg.backend.restaurant.adapters.out.restaurant;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.util.UUID;

@Entity
@Table(name = "addresses", schema = "kdg_restaurants")
public class AddressJpaEntity {

    @Id
    @GeneratedValue
    private UUID id;

    private String street;
    private String number;
    private String city;
    private String postalCode;

    private String country;

    protected AddressJpaEntity() {}

    public AddressJpaEntity(String street, String number, String city, String postalCode, String country) {
        this.street = street;
        this.number = number;
        this.city = city;
        this.postalCode = postalCode;
        this.country = country;
    }

    public UUID getId() { return id; }
    public String getStreet() { return street; }

    public String getNumber() {
        return number;
    }

    public String getCity() { return city; }
    public String getPostalCode() { return postalCode; }
    public String getCountry() { return country; }
}