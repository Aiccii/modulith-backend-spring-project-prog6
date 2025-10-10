package be.kdg.backend.restaurant.domain.owner;

import be.kdg.backend.restaurant.domain.restaurant.RestaurantId;

public class Owner {
    private OwnerId id;
    private String firstName;
    private String lastName;
    private String email;
    private String password;
    private RestaurantId restaurantId;


    public Owner(OwnerId id, String firstName, String lastName, String email, String password, RestaurantId restaurantId) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.password = password;
        this.restaurantId = restaurantId;
    }

    public Owner(String firstName, String lastName, String email, String password, RestaurantId restaurantId) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.password = password;
        this.restaurantId = restaurantId;
    }

    public Owner(OwnerId id, String firstName, String lastName, String email, String password) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.password = password;
    }

    public Owner(String firstName, String lastName, String password, String email) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.password = password;
        this.email = email;
    }

    public OwnerId getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public RestaurantId getRestaurantId() {
        return restaurantId;
    }

    public void setRestaurantId(RestaurantId restaurantId) {
        this.restaurantId = restaurantId;
    }
}
