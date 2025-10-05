package be.kdg.backend.restaurant.adapters.out.restaurant;

import jakarta.persistence.*;

import java.time.DayOfWeek;
import java.time.LocalTime;
import java.util.UUID;

@Entity
@Table(name = "opening_hours", schema = "kdg_restaurants")
public class OpeningHoursJpaEntity {

    @Id
    @GeneratedValue
    private UUID id;

    private LocalTime openingTime;
    private LocalTime closingTime;
    private DayOfWeek dayOfWeek;



    protected OpeningHoursJpaEntity() {}

    public OpeningHoursJpaEntity(LocalTime openingTime, LocalTime closingTime, DayOfWeek dayOfWeek) {
        this.openingTime = openingTime;
        this.closingTime = closingTime;
        this.dayOfWeek = dayOfWeek;
    }

    public UUID getId() {
        return id;
    }

    public LocalTime getOpeningTime() {
        return openingTime;
    }

    public LocalTime getClosingTime() {
        return closingTime;
    }

    public DayOfWeek getDayOfWeek() {
        return dayOfWeek;
    }
}