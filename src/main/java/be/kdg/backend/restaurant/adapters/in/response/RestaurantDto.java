package be.kdg.backend.restaurant.adapters.in.response;

import be.kdg.backend.restaurant.domain.restaurant.Address;
import be.kdg.backend.restaurant.domain.restaurant.CuisineType;
import be.kdg.backend.restaurant.domain.restaurant.OpeningHoursSchedule;
import be.kdg.backend.restaurant.domain.restaurant.Restaurant;

public record RestaurantDto(
        String name,
        Address address,
        String email,
        String imageUrl,
        CuisineType cuisineType,
        Integer preparationTimeInMinutes,
        OpeningHoursSchedule openingHoursSchedule,
        boolean isOpen,
        boolean manualOverrideActive
) {

    public static RestaurantDto fromDomain(Restaurant restaurant) {
        return new RestaurantDto(
                restaurant.getName(),
                restaurant.getAddress(),
                restaurant.getEmail(),
                restaurant.getImageUrl(),
                restaurant.getCuisineType(),
                restaurant.getPreparationTimeInMinutes(),
                restaurant.getOpeningHoursSchedule(),
                restaurant.isOpen(),
                restaurant.isManualOverrideActive()
        );
    }

}
