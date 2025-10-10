package be.kdg.backend.restaurant.ports.in.restaurant;

import be.kdg.backend.restaurant.domain.owner.OwnerId;
import be.kdg.backend.restaurant.domain.restaurant.Restaurant;
import org.springframework.util.Assert;

public record CreateRestaurantCommand(OwnerId ownerId, Restaurant restaurant) {

    public CreateRestaurantCommand {
        Assert.notNull(restaurant, "Restaurant must not be null");
        Assert.hasText(restaurant.getName(), "Restaurant name must not be empty");
        Assert.hasText(restaurant.getEmail(), "Restaurant name must not be empty");
        Assert.notNull(restaurant.getAddress(), "Address must not be null");
        Assert.notNull(restaurant.getCuisineType(), "Cuisine type must not be null");
    }

}
