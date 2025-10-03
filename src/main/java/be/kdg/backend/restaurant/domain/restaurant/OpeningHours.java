package be.kdg.backend.restaurant.domain.restaurant;

import java.time.DayOfWeek;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class OpeningHours {

    private final DayOfWeek dayOfWeek;
    private final LocalTime openingTime;
    private final LocalTime closingTime;

    public OpeningHours(DayOfWeek day, LocalTime openTime, LocalTime closeTime) {
        if (closeTime.isBefore(openTime)) {
            throw new IllegalArgumentException("Closing time must be after opening time");
        }
        this.dayOfWeek = day;
        this.openingTime = openTime;
        this.closingTime = closeTime;
    }

    public boolean isOpenAt(LocalDateTime dateTime) {
        return dateTime.getDayOfWeek() == dayOfWeek &&
                !dateTime.toLocalTime().isBefore(openingTime) &&
                !dateTime.toLocalTime().isAfter(closingTime);
    }


    public DayOfWeek getDayOfWeek() {
        return dayOfWeek;
    }

    public LocalTime getOpeningTime() {
        return openingTime;
    }

    public LocalTime getClosingTime() {
        return closingTime;
    }
}
