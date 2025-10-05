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
        return repository.findById(restaurant.uuid())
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

                    return new Restaurant(RestaurantId.of(entity.getId()),entity.getName(),mapAddressJpaToDomain(entity.getAddress()),
                            entity.getEmail(),entity.getImageUrl(),entity.getCuisineType(),entity.getPreparationTimeInMinutes(),mapOpeningHoursJpaToDomain(entity.getOpeningHours()), eventWindow);

                });
    }



    /**
     * @return
     */
    @Override
    public List<Restaurant> findAll() {
        return repository.findAll()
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
                            mapOpeningHoursJpaToDomain(entity.getOpeningHours()),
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
        return null;
    }

    /**
     * @param restaurant
     * @return
     */
    @Override
    public Restaurant save(Restaurant restaurant) {
        return null;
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
                mapOpeningHoursToJpa(restaurant.getOpeningHours())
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
                mapOpeningHoursJpaToDomain(entity.getOpeningHours())
        );
    }

    // address and opening hours mappers
    private AddressJpaEntity mapAddressToJpa(Address address) {
        return new AddressJpaEntity(
                address.getStreet(),
                address.getNumber(),
                address.getNumber(),
                address.getCity(),
                address.getPostalCode()
        );
    }



    private OpeningHoursJpaEntity mapOpeningHoursToJpa(OpeningHours openingHours) {
        return new OpeningHoursJpaEntity(
                openingHours.getOpeningTime(),
                openingHours.getClosingTime(),
                openingHours.getDayOfWeek()
        );
    }



}


//    private static final Logger log = LoggerFactory.getLogger(PiggybankJpaAdapter.class);
//
//    private final PiggyBankJpaRepository piggybanks;
//
//    public PiggybankJpaAdapter(PiggyBankJpaRepository piggybanks) {
//        this.piggybanks = piggybanks;
//    }
//
//    @Override
//    public Optional<Piggybank> loadBy(FamilyId owner) {
//        return this.piggybanks.findByOwner(owner.uuid())
//                .map(entity -> {
//                    // Load only events from balanceDate onwards
//                    List<PiggybankEventJpaEntity> windowEventEntities = this.piggybanks
//                            .findEventsByPiggybankAndFromDate(entity.getUuid(), entity.getBalanceDate());
//
//                    List<DomainEvent> windowEvents = windowEventEntities.stream()
//                            .map(this::mapJpaEventToDomain)
//                            .toList();
//
//                    PiggybankEventWindow eventWindow = new PiggybankEventWindow(
//                            entity.getBaseBalance(),
//                            entity.getBalanceDate(),
//                            windowEvents
//                    );
//
//                    return new Piggybank(PiggybankId.of(entity.getUuid()), FamilyId.of(entity.getOwner()), eventWindow);
//                });
//    }