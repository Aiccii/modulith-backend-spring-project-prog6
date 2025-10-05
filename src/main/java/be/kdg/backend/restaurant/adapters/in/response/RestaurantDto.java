package be.kdg.backend.restaurant.adapters.in.response;

import be.kdg.backend.restaurant.domain.restaurant.Address;
import be.kdg.backend.restaurant.domain.restaurant.CuisineType;
import be.kdg.backend.restaurant.domain.restaurant.OpeningHours;

public record RestaurantDto(
        String name,
        Address address,
        String email,
        String imageUrl,
        CuisineType cuisineType,
        Integer preparationTimeInMinutes,
        OpeningHours openingHours
) {
}
