package be.kdg.backend.restaurant.adapters.in.request;

import be.kdg.backend.restaurant.domain.restaurant.Address;
import be.kdg.backend.restaurant.domain.restaurant.CuisineType;
import be.kdg.backend.restaurant.domain.restaurant.OpeningHoursSchedule;
import be.kdg.backend.restaurant.domain.restaurant.OpeningHoursScheduleDeserializer;
import be.kdg.backend.restaurant.domain.restaurant.PriceRange;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

import java.util.Set;


public record CreateRestaurantRequest(
        String name,
        Address address,
        String email,
        String imageUrl,
        CuisineType cuisineType,
        Integer preparationTimeInMinutes,
        @JsonDeserialize(using = OpeningHoursScheduleDeserializer.class)
        OpeningHoursSchedule openingHoursSchedule,
        PriceRange priceRange) {
}
