package be.kdg.backend.restaurant.adapters.in.request;

import be.kdg.backend.restaurant.domain.owner.OwnerId;
import be.kdg.backend.restaurant.domain.restaurant.Address;
import be.kdg.backend.restaurant.domain.restaurant.CuisineType;
import be.kdg.backend.restaurant.domain.restaurant.OpeningHoursSchedule;

public record CreateRestaurantRequest(OwnerId ownerId,
                                      String name,
                                      Address address,
                                      String email,
                                      String imageUrl,
                                      CuisineType cuisineType,
                                      Integer preparationTimeInMinutes,
                                      OpeningHoursSchedule openingHoursSchedule) {
}
