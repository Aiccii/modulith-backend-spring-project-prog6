package be.kdg.backend.restaurant.adapters.in.response;

import be.kdg.backend.restaurant.domain.restaurant.Address;
import be.kdg.backend.restaurant.domain.restaurant.CuisineType;
import be.kdg.backend.restaurant.domain.restaurant.OpeningHours;
import be.kdg.backend.restaurant.domain.restaurant.Restaurant;

public record RestaurantDto(
        String name,
        Address address,
        String email,
        String imageUrl,
        CuisineType cuisineType,
        Integer preparationTimeInMinutes,
        OpeningHours openingHours
) {

    public static RestaurantDto fromDomain(Restaurant restaurant) {
        return new RestaurantDto(
                restaurant.getName(),
                restaurant.getAddress(),
                restaurant.getEmail(),
                restaurant.getImageUrl(),
                restaurant.getCuisineType(),
                restaurant.getPreparationTimeInMinutes(),
                restaurant.getOpeningHours()
        );
    }

}
