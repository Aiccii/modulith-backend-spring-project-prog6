package be.kdg.backend.restaurant.adapters.out.owner;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Entity
@Getter
@Setter
@Table(name = "owners", schema = "kdg_restaurants")
public class OwnerJpaEntity {

    @Id
    private UUID id;
    private String firstName;
    private String lastName;
    private String email;
    private String password;
    private UUID restaurantId;


    public OwnerJpaEntity() {
    }


    public OwnerJpaEntity(UUID id, String firstName, String lastName, String email, String password) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.password = password;
    }


    public OwnerJpaEntity(String firstName, String lastName, String email, String password) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.password = password;
    }
}

