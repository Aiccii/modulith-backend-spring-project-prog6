package be.kdg.backend.restaurant.domain.restaurant;

import be.kdg.backend.common.events.DomainEvent;
import be.kdg.backend.restaurant.adapters.out.AddressJpaEntity;
import be.kdg.backend.restaurant.adapters.out.OpeningHoursJpaEntity;

import java.util.ArrayList;
import java.util.List;

public class Restaurant {

    private RestaurantId id;
    private final String name;
    private final Address address;
    private final String email;
    private final String imageUrl;
    private final CuisineType cuisineType;
    private final Integer preparationTimeInMinutes;
    private final OpeningHours openingHours;

    private RestaurantEventWindow eventWindow;

    private final List<DomainEvent> uncommittedEvents = new ArrayList<>();



    public Restaurant(RestaurantId id, String name, Address address, String email, String imageUrl, CuisineType cuisineType, Integer preparationTimeInMinutes, OpeningHours openingHours, RestaurantEventWindow eventWindow) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.email = email;
        this.imageUrl = imageUrl;
        this.cuisineType = cuisineType;
        this.preparationTimeInMinutes = preparationTimeInMinutes;
        this.openingHours = openingHours;
        this.eventWindow = eventWindow;
    }




    public Restaurant(String name, Address address, String email, String imageUrl, CuisineType cuisineType, Integer preparationTimeInMinutes, OpeningHours openingHours, RestaurantEventWindow eventWindow) {
        this.name = name;
        this.address = address;
        this.email = email;
        this.imageUrl = imageUrl;
        this.cuisineType = cuisineType;
        this.preparationTimeInMinutes = preparationTimeInMinutes;
        this.openingHours = openingHours;
        this.eventWindow = eventWindow;
    }




    public Restaurant(RestaurantId restaurantId, String name, Address address, String email, String imageUrl, CuisineType cuisineType, Integer preparationTimeInMinutes, OpeningHours openingHours) {
        this.id = restaurantId;
        this.name = name;
        this.address = address;
        this.email = email;
        this.imageUrl = imageUrl;
        this.cuisineType = cuisineType;
        this.preparationTimeInMinutes = preparationTimeInMinutes;
        this.openingHours = openingHours;
    }

    public Restaurant(String name, Address address, String email, String imageUrl, CuisineType cuisineType, Integer preparationTimeInMinutes, OpeningHours openingHours) {
        this.name = name;
        this.address = address;
        this.email = email;
        this.imageUrl = imageUrl;
        this.cuisineType = cuisineType;
        this.preparationTimeInMinutes = preparationTimeInMinutes;
        this.openingHours = openingHours;
    }

    public RestaurantId getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Address getAddress() {
        return address;
    }

    public String getEmail() {
        return email;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public CuisineType getCuisineType() {
        return cuisineType;
    }

    public Integer getPreparationTimeInMinutes() {
        return preparationTimeInMinutes;
    }

    public OpeningHours getOpeningHours() {
        return openingHours;
    }


    public List<DomainEvent> getUncommittedEvents() {
        return uncommittedEvents;
    }

    public RestaurantEventWindow getEventWindow() {
        return eventWindow;
    }
}
