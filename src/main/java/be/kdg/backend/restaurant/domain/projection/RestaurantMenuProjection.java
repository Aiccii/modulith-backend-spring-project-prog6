package be.kdg.backend.restaurant.domain.projection;

import be.kdg.backend.restaurant.domain.restaurant.PriceRange;
import be.kdg.backend.restaurant.domain.restaurant.RestaurantId;

// A Projection has no domain events
public class RestaurantMenuProjection {
    private RestaurantId restaurantId;
    private String restaurantName;
    private int publishedDishCount;
    private int outOfStockDishCount;
    private int totalDishCount;
    private PriceRange priceRange;

    public RestaurantMenuProjection(RestaurantId restaurantId, String restaurantName, int publishedDishCount, int outOfStockDishCount, int totalDishCount, PriceRange priceRange) {
        this.restaurantId = restaurantId;
        this.restaurantName = restaurantName;
        this.publishedDishCount = publishedDishCount;
        this.outOfStockDishCount = outOfStockDishCount;
        this.totalDishCount = totalDishCount;
        this.priceRange = priceRange;
    }

    public RestaurantMenuProjection incrementPublishedDishes() {
        this.publishedDishCount++;
        this.totalDishCount++;
        return this;
    }

    public RestaurantMenuProjection decrementPublishedDishes() {
        this.publishedDishCount--;
        return this;
    }

    public RestaurantMenuProjection incrementOutOfStockDishes() {
        this.outOfStockDishCount++;
        this.publishedDishCount--;
        return this;
    }

    public RestaurantMenuProjection decrementOutOfStockDishes() {
        this.outOfStockDishCount--;
        this.publishedDishCount++;
        return this;
    }

    public RestaurantMenuProjection updatePriceRange(PriceRange newPriceRange) {
        this.priceRange = newPriceRange;
        return this;
    }

    public RestaurantId getRestaurantId() {
        return restaurantId;
    }

    public String getRestaurantName() {
        return restaurantName;
    }

    public int getPublishedDishCount() {
        return publishedDishCount;
    }

    public int getOutOfStockDishCount() {
        return outOfStockDishCount;
    }

    public int getTotalDishCount() {
        return totalDishCount;
    }

    public PriceRange getPriceRange() {
        return priceRange;
    }

    @Override
    public String toString() {
        return "RestaurantMenuProjection{" +
                "restaurantId=" + restaurantId +
                ", restaurantName='" + restaurantName + '\'' +
                ", publishedDishCount=" + publishedDishCount +
                ", outOfStockDishCount=" + outOfStockDishCount +
                ", totalDishCount=" + totalDishCount +
                ", priceRange=" + priceRange +
                '}';
    }
}
