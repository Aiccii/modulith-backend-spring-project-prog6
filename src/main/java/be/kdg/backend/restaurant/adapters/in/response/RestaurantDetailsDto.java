package be.kdg.backend.restaurant.adapters.in.response;

import java.util.List;

public record RestaurantDetailsDto(
        RestaurantDto restaurant,
        List<DishDto> dishes
) {
}
