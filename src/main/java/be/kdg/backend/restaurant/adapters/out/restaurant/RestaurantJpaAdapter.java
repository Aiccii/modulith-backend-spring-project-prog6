package be.kdg.backend.restaurant.adapters.out.restaurant;

import be.kdg.backend.common.events.DomainEvent;
import be.kdg.backend.common.events.EventCatalogue;
import be.kdg.backend.common.events.PriceRangeDecreaseEvent;
import be.kdg.backend.common.events.PriceRangeIncreaseEvent;
import be.kdg.backend.restaurant.domain.restaurant.*;
import be.kdg.backend.restaurant.ports.out.restaurant.CreateRestaurantPort;
import be.kdg.backend.restaurant.ports.out.restaurant.DeleteRestaurantPort;
import be.kdg.backend.restaurant.ports.out.restaurant.LoadRestaurantsPort;
import be.kdg.backend.restaurant.ports.out.restaurant.UpdateRestaurantsPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;


@Repository
public class RestaurantJpaAdapter implements LoadRestaurantsPort, UpdateRestaurantsPort, CreateRestaurantPort, DeleteRestaurantPort {

    private static final Logger log = LoggerFactory.getLogger(RestaurantJpaAdapter.class);

    private final RestaurantJpaRepository repository;

    public RestaurantJpaAdapter(RestaurantJpaRepository repository) {
        this.repository = repository;
    }



    /**
     * @param restaurant
     * @return
     */
    @Override
    public Optional<Restaurant> findById(RestaurantId restaurant) {
        return repository.findByIdWithAddress(restaurant.uuid())
                .map(entity -> {
                    List<RestaurantEventJpaEntity> windowEventEntities = this.repository
                            .findEventsByRestaurantAndFromDate(entity.getId(), entity.getPriceRangeDate());


                    List<DomainEvent> windowEvents = windowEventEntities.stream()
                            .map(this::mapJpaEventToDomain)
                            .toList();

                    RestaurantEventWindow eventWindow = new RestaurantEventWindow(
                            entity.getPriceRange(),
                            entity.getPriceRangeDate(),
                            windowEvents
                    );

                    return new Restaurant(
                            RestaurantId.of(entity.getId()),
                            entity.getName(),
                            mapAddressJpaToDomain(entity.getAddress()),
                            entity.getEmail(),
                            entity.getImageUrl(),
                            entity.getCuisineType(),
                            entity.getPreparationTimeInMinutes(),
                            mapOpeningHoursScheduleJpaToDomain(entity.getOpeningHours()),
                            entity.getPriceRange(),
                            entity.isManuallyOpen(),
                            entity.isManualOverrideActive(),
                            eventWindow
                    );
                });
    }



    /**
     * @return
     */
    @Override
    public List<Restaurant> findAll() {
        return repository.findAllWithAddress()
                .stream()
                .map(entity -> {
                    // Load all events for this restaurant from the event table
                    List<RestaurantEventJpaEntity> windowEventEntities = repository
                            .findEventsByRestaurantAndFromDate(entity.getId(), entity.getPriceRangeDate());

                    List<DomainEvent> windowEvents = windowEventEntities.stream()
                            .map(this::mapJpaEventToDomain)
                            .toList();

                    // Create an event window that stores historical price evolution
                    RestaurantEventWindow eventWindow = new RestaurantEventWindow(
                            entity.getPriceRange(),
                            entity.getPriceRangeDate(),
                            windowEvents
                    );

                    // Map to domain aggregate
                    return new Restaurant(
                            RestaurantId.of(entity.getId()),
                            entity.getName(),
                            mapAddressJpaToDomain(entity.getAddress()),
                            entity.getEmail(),
                            entity.getImageUrl(),
                            entity.getCuisineType(),
                            entity.getPreparationTimeInMinutes(),
                            mapOpeningHoursScheduleJpaToDomain(entity.getOpeningHours()),
                            entity.getPriceRange(),
                            entity.isManuallyOpen(),
                            entity.isManualOverrideActive(),
                            eventWindow
                    );
                })
                .toList();
    }


    /**
     * @param restaurant
     * @return
     */
    @Override
    public Restaurant update(Restaurant restaurant) {
        RestaurantJpaEntity existing = repository.findByIdWithAddress(restaurant.getId().uuid())
                .orElseThrow(() -> new IllegalArgumentException("Restaurant not found"));

        // Update manual state
        existing.setManuallyOpen(restaurant.isManuallyOpen());
        existing.setManualOverrideActive(restaurant.isManualOverrideActive());

        // Update opening hours - clear and add to existing collection (required for orphanRemoval)
        List<OpeningHoursJpaEntity> newHours = mapOpeningHoursScheduleToJpa(restaurant.getOpeningHoursSchedule());
        existing.getOpeningHours().clear();
        existing.getOpeningHours().addAll(newHours);

        RestaurantJpaEntity updated = repository.save(existing);

        return mapToDomainWithEventWindow(updated);
    }

    /**
     * @param restaurant
     * @return
     */
    @Override
    public Restaurant save(Restaurant restaurant) {
        return create(restaurant);
    }

    /**
     * @param id
     */
    @Override
    public void deleteById(UUID id) {

    }


    private DomainEvent mapJpaEventToDomain(RestaurantEventJpaEntity jpaEvent) {
        return switch (EventCatalogue.valueOf(jpaEvent.getEventType())) {
            case PRICE_INCREASE -> new PriceRangeIncreaseEvent(
                    jpaEvent.getId(),
                    EventCatalogue.PRICE_INCREASE,
                    jpaEvent.getDate(),
                    jpaEvent.getRestaurantId(),
                    jpaEvent.getPriceRange()
            );
            case PRICE_DECREASE -> new PriceRangeDecreaseEvent(
                    jpaEvent.getId(),
                    EventCatalogue.PRICE_DECREASE,
                    jpaEvent.getDate(),
                    jpaEvent.getRestaurantId(),
                    jpaEvent.getPriceRange()
            );
            // Order events are not stored in restaurant event window
            case ORDER_ACCEPTED, ORDER_REJECTED, ORDER_READY ->
                    throw new IllegalArgumentException("Order events should not be in restaurant event window");
            case ORDER_PICKED_UP -> null;
            case ORDER_DELIVERED -> null;
            case DISH_PUBLISHED -> null;
            case DISH_UNPUBLISHED -> null;
            case DISH_OUT_OF_STOCK -> null;
        };
    }


    private Address mapAddressJpaToDomain(AddressJpaEntity jpa) {
        return new Address(
                jpa.getStreet(),
                jpa.getNumber(),
                jpa.getPostalCode(),
                jpa.getCity(),
                jpa.getCountry()
        );
    }


    private OpeningHours mapOpeningHoursJpaToDomain(OpeningHoursJpaEntity openingHoursJpa) {
        return new OpeningHours(
                openingHoursJpa.getDayOfWeek(),
                openingHoursJpa.getOpeningTime(),
                openingHoursJpa.getClosingTime()
        );
    }

    private OpeningHoursSchedule mapOpeningHoursScheduleJpaToDomain(List<OpeningHoursJpaEntity> jpaEntities) {
        List<OpeningHours> hours = jpaEntities.stream()
                .map(this::mapOpeningHoursJpaToDomain)
                .toList();
        return new OpeningHoursSchedule(hours);
    }



    /**
     * @param restaurant
     * @return
     */
    @Override
    public Restaurant create(Restaurant restaurant) {
        RestaurantJpaEntity entity = mapToJpa(restaurant);

        RestaurantJpaEntity jpaEntity = repository.save(entity);

        return mapToDomain(jpaEntity);
    }

    /**
     * @param id
     */
    @Override
    public void deleteRestaurant(Long id) {

    }



    private RestaurantJpaEntity mapToJpa(Restaurant restaurant) {
        return new RestaurantJpaEntity(
                restaurant.getId().uuid(),
                restaurant.getName(),
                mapAddressToJpa(restaurant.getAddress()),
                restaurant.getEmail(),
                restaurant.getImageUrl(),
                restaurant.getCuisineType(),
                restaurant.getPreparationTimeInMinutes(),
                mapOpeningHoursScheduleToJpa(restaurant.getOpeningHoursSchedule()),
                restaurant.isManuallyOpen(),
                restaurant.isManualOverrideActive()
        );
    }


    private Restaurant mapToDomain(RestaurantJpaEntity entity) {
        return new Restaurant(
                RestaurantId.of(entity.getId()),
                entity.getName(),
                mapAddressJpaToDomain(entity.getAddress()),
                entity.getEmail(),
                entity.getImageUrl(),
                entity.getCuisineType(),
                entity.getPreparationTimeInMinutes(),
                mapOpeningHoursScheduleJpaToDomain(entity.getOpeningHours()),
                entity.getPriceRange()
        );
    }

    private Restaurant mapToDomainWithEventWindow(RestaurantJpaEntity entity) {
        List<RestaurantEventJpaEntity> windowEventEntities = repository
                .findEventsByRestaurantAndFromDate(entity.getId(), entity.getPriceRangeDate());

        List<DomainEvent> windowEvents = windowEventEntities.stream()
                .map(this::mapJpaEventToDomain)
                .toList();

        RestaurantEventWindow eventWindow = new RestaurantEventWindow(
                entity.getPriceRange(),
                entity.getPriceRangeDate(),
                windowEvents
        );

        return new Restaurant(
                RestaurantId.of(entity.getId()),
                entity.getName(),
                mapAddressJpaToDomain(entity.getAddress()),
                entity.getEmail(),
                entity.getImageUrl(),
                entity.getCuisineType(),
                entity.getPreparationTimeInMinutes(),
                mapOpeningHoursScheduleJpaToDomain(entity.getOpeningHours()),
                entity.getPriceRange(),
                entity.isManuallyOpen(),
                entity.isManualOverrideActive(),
                eventWindow
        );
    }

    // address and opening hours mappers
    private AddressJpaEntity mapAddressToJpa(Address address) {
        return new AddressJpaEntity(
                address.getStreet(),
                address.getNumber(),
                address.getCity(),
                address.getPostalCode(),
                address.getCountry()
        );
    }



    private OpeningHoursJpaEntity mapOpeningHoursToJpa(OpeningHours openingHours) {
        return new OpeningHoursJpaEntity(
                openingHours.getOpeningTime(),
                openingHours.getClosingTime(),
                openingHours.getDayOfWeek()
        );
    }

    private List<OpeningHoursJpaEntity> mapOpeningHoursScheduleToJpa(OpeningHoursSchedule schedule) {
        return schedule.getAllHours().stream()
                .map(this::mapOpeningHoursToJpa)
                .collect(java.util.stream.Collectors.toList());  // Use Collectors.toList() for mutable list
    }



}
