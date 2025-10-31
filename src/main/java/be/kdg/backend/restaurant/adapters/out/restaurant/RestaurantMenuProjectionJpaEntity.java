package be.kdg.backend.restaurant.adapters.out.restaurant;

import be.kdg.backend.restaurant.domain.restaurant.PriceRange;
import jakarta.persistence.*;

import java.util.UUID;

@Entity
@Table(name = "restaurant_menu_projection", schema = "kdg_restaurants")
public class RestaurantMenuProjectionJpaEntity {

    @Id
    private UUID restaurantId;

    @Column(nullable = false)
    private String restaurantName;

    @Column(nullable = false)
    private int publishedDishCount;

    @Column(nullable = false)
    private int outOfStockDishCount;

    @Column(nullable = false)
    private int totalDishCount;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PriceRange priceRange;

    public RestaurantMenuProjectionJpaEntity() {
    }

    public RestaurantMenuProjectionJpaEntity(UUID restaurantId, String restaurantName, int publishedDishCount, int outOfStockDishCount, int totalDishCount, PriceRange priceRange) {
        this.restaurantId = restaurantId;
        this.restaurantName = restaurantName;
        this.publishedDishCount = publishedDishCount;
        this.outOfStockDishCount = outOfStockDishCount;
        this.totalDishCount = totalDishCount;
        this.priceRange = priceRange;
    }

    public UUID getRestaurantId() {
        return restaurantId;
    }

    public void setRestaurantId(UUID restaurantId) {
        this.restaurantId = restaurantId;
    }

    public String getRestaurantName() {
        return restaurantName;
    }

    public void setRestaurantName(String restaurantName) {
        this.restaurantName = restaurantName;
    }

    public int getPublishedDishCount() {
        return publishedDishCount;
    }

    public void setPublishedDishCount(int publishedDishCount) {
        this.publishedDishCount = publishedDishCount;
    }

    public int getOutOfStockDishCount() {
        return outOfStockDishCount;
    }

    public void setOutOfStockDishCount(int outOfStockDishCount) {
        this.outOfStockDishCount = outOfStockDishCount;
    }

    public int getTotalDishCount() {
        return totalDishCount;
    }

    public void setTotalDishCount(int totalDishCount) {
        this.totalDishCount = totalDishCount;
    }

    public PriceRange getPriceRange() {
        return priceRange;
    }

    public void setPriceRange(PriceRange priceRange) {
        this.priceRange = priceRange;
    }
}

