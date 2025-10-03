package be.kdg.backend.restaurant.domain.owner;

import be.kdg.backend.restaurant.domain.restaurant.RestaurantId;

public class Owner {
    private OwnerId id;
    private String firstName;
    private String lastName;
    private String email;
    private String password;
    private RestaurantId restaurantId;
}
