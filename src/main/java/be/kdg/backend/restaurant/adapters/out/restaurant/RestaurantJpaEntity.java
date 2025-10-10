package be.kdg.backend.restaurant.adapters.out.restaurant;

import be.kdg.backend.restaurant.domain.owner.OwnerId;
import be.kdg.backend.restaurant.domain.restaurant.CuisineType;
import be.kdg.backend.restaurant.domain.restaurant.PriceRange;
import jakarta.persistence.*;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Getter
@Table(name = "restaurants", schema = "kdg_restaurants")
public class RestaurantJpaEntity {

    @Id
    private UUID id;

    @Column
    private String name;

    @ManyToOne(fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private AddressJpaEntity address;

    @Column
    private String email;

    @Column
    private String imageUrl;

    @Enumerated(EnumType.STRING)
    private CuisineType cuisineType;

    @Column
    private Integer preparationTimeInMinutes;

    @ManyToOne(fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private OpeningHoursJpaEntity openingHours;

    @Column(name = "price_range_date", nullable = false)
    private LocalDateTime priceRangeDate;

    @Column(name = "price_range")
    @Enumerated(EnumType.STRING)
    private PriceRange priceRange;

    @OneToMany(mappedBy = "restaurant", fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
    private List<RestaurantEventJpaEntity> events = new ArrayList<>();


    public RestaurantJpaEntity() {
    }


    public RestaurantJpaEntity(UUID id, String name, AddressJpaEntity address, String email, String imageUrl, CuisineType cuisineType, Integer preparationTimeInMinutes, OpeningHoursJpaEntity openingHours) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.email = email;
        this.imageUrl = imageUrl;
        this.cuisineType = cuisineType;
        this.preparationTimeInMinutes = preparationTimeInMinutes;
        this.openingHours = openingHours;
        priceRangeDate = LocalDateTime.now();

    }

//    public RestaurantJpaEntity(UUID owner) {
//        this();
//        this.owner = owner;
//    }



    public RestaurantJpaEntity(String name, AddressJpaEntity address, String email, String imageUrl, CuisineType cuisineType, Integer preparationTimeInMinutes, OpeningHoursJpaEntity openingHours) {
        this.name = name;
        this.address = address;
        this.email = email;
        this.imageUrl = imageUrl;
        this.cuisineType = cuisineType;
        this.preparationTimeInMinutes = preparationTimeInMinutes;
        this.openingHours = openingHours;
        priceRangeDate = LocalDateTime.now();
    }

    public RestaurantJpaEntity(UUID id, String name, AddressJpaEntity address, String email, String imageUrl, CuisineType cuisineType, Integer preparationTimeInMinutes, OpeningHoursJpaEntity openingHours, UUID owner, LocalDateTime priceRangeDate, PriceRange priceRange) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.email = email;
        this.imageUrl = imageUrl;
        this.cuisineType = cuisineType;
        this.preparationTimeInMinutes = preparationTimeInMinutes;
        this.openingHours = openingHours;
        this.priceRangeDate = priceRangeDate;
        this.priceRange = priceRange;
    }

    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public AddressJpaEntity getAddress() {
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

    public OpeningHoursJpaEntity getOpeningHours() {
        return openingHours;
    }

    public LocalDateTime getPriceRangeDate() {
        return priceRangeDate;
    }

    public PriceRange getPriceRange() {
        return priceRange;
    }

    public List<RestaurantEventJpaEntity> getEvents() {
        return events;
    }
}

