package be.kdg.backend.restaurant.ports.in.projection;

public interface RestaurantMenuProjector {
    void project(DishPublishedProjectionCommand command);
    void project(DishUnpublishedProjectionCommand command);
    void project(DishMarkedOutOfStockProjectionCommand command);
    void project(PriceRangeChangedProjectionCommand command);
}

