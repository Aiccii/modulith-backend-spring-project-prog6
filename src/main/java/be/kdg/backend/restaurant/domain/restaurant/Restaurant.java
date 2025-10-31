package be.kdg.backend.restaurant.domain.restaurant;

import be.kdg.backend.common.events.DomainEvent;

import java.time.LocalDateTime;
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
    private final OpeningHoursSchedule openingHoursSchedule;
    private final PriceRange priceRange;

    // manuale open/close state
    private boolean manuallyOpen;
    private boolean manualOverrideActive;

    private RestaurantEventWindow eventWindow;

    private final List<DomainEvent> uncommittedEvents = new ArrayList<>();



    public Restaurant(RestaurantId id, String name, Address address, String email, String imageUrl, CuisineType cuisineType, Integer preparationTimeInMinutes, OpeningHoursSchedule openingHoursSchedule, PriceRange priceRange, RestaurantEventWindow eventWindow) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.email = email;
        this.imageUrl = imageUrl;
        this.cuisineType = cuisineType;
        this.preparationTimeInMinutes = preparationTimeInMinutes;
        this.openingHoursSchedule = openingHoursSchedule;
        this.priceRange = priceRange;
        this.eventWindow = eventWindow;
        this.manuallyOpen = false;
        this.manualOverrideActive = false;
    }

    public Restaurant(RestaurantId id, String name, Address address, String email, String imageUrl, CuisineType cuisineType, Integer preparationTimeInMinutes, OpeningHoursSchedule openingHoursSchedule, PriceRange priceRange, boolean manuallyOpen, boolean manualOverrideActive, RestaurantEventWindow eventWindow) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.email = email;
        this.imageUrl = imageUrl;
        this.cuisineType = cuisineType;
        this.preparationTimeInMinutes = preparationTimeInMinutes;
        this.openingHoursSchedule = openingHoursSchedule;
        this.priceRange = priceRange;
        this.manuallyOpen = manuallyOpen;
        this.manualOverrideActive = manualOverrideActive;
        this.eventWindow = eventWindow;
    }

    public Restaurant(String name, Address address, String email, String imageUrl, CuisineType cuisineType, Integer preparationTimeInMinutes, OpeningHoursSchedule openingHoursSchedule, PriceRange priceRange, RestaurantEventWindow eventWindow) {
        this.name = name;
        this.address = address;
        this.email = email;
        this.imageUrl = imageUrl;
        this.cuisineType = cuisineType;
        this.preparationTimeInMinutes = preparationTimeInMinutes;
        this.openingHoursSchedule = openingHoursSchedule;
        this.priceRange = priceRange;
        this.eventWindow = eventWindow;
        this.manuallyOpen = false;
        this.manualOverrideActive = false;
    }

    public Restaurant(RestaurantId restaurantId, String name, Address address, String email, String imageUrl, CuisineType cuisineType, Integer preparationTimeInMinutes, OpeningHoursSchedule openingHoursSchedule, PriceRange priceRange) {
        this.id = restaurantId;
        this.name = name;
        this.address = address;
        this.email = email;
        this.imageUrl = imageUrl;
        this.cuisineType = cuisineType;
        this.preparationTimeInMinutes = preparationTimeInMinutes;
        this.openingHoursSchedule = openingHoursSchedule;
        this.priceRange = priceRange;
        this.manuallyOpen = false;
        this.manualOverrideActive = false;
    }

    public Restaurant(String name, Address address, String email, String imageUrl, CuisineType cuisineType, Integer preparationTimeInMinutes, OpeningHoursSchedule openingHoursSchedule, PriceRange priceRange) {
        this.name = name;
        this.address = address;
        this.email = email;
        this.imageUrl = imageUrl;
        this.cuisineType = cuisineType;
        this.preparationTimeInMinutes = preparationTimeInMinutes;
        this.openingHoursSchedule = openingHoursSchedule;
        this.priceRange = priceRange;
        this.manuallyOpen = false;
        this.manualOverrideActive = false;
    }

    // Business methods for manual open/close
    public void manuallyOpen() {
        this.manuallyOpen = true;
        this.manualOverrideActive = true;
    }

    public void manuallyClose() {
        this.manuallyOpen = false;
        this.manualOverrideActive = true;
    }

    public void clearManualOverride() {
        this.manualOverrideActive = false;
    }

    // Check if restaurant is currently open
    // Manual override takes precedence over scheduled hours
    public boolean isOpen() {
        return isOpenAt(LocalDateTime.now());
    }

    // Check if restaurant is open at a specific date/time
    // Manual override takes precedence over scheduled hours
    public boolean isOpenAt(LocalDateTime dateTime) {
        if (manualOverrideActive) {
            return manuallyOpen;
        }
        return openingHoursSchedule.isOpenAt(dateTime);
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

    public OpeningHoursSchedule getOpeningHoursSchedule() {
        return openingHoursSchedule;
    }

    public boolean isManuallyOpen() {
        return manuallyOpen;
    }

    public boolean isManualOverrideActive() {
        return manualOverrideActive;
    }

    public List<DomainEvent> getUncommittedEvents() {
        return uncommittedEvents;
    }

    public RestaurantEventWindow getEventWindow() {
        return eventWindow;
    }

    public PriceRange getPriceRange() {
        return priceRange;
    }
}
