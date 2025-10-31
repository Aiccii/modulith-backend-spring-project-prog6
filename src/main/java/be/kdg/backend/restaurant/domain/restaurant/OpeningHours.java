package be.kdg.backend.restaurant.domain.restaurant;

import java.time.DayOfWeek;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class OpeningHours {

    private DayOfWeek dayOfWeek;
    private LocalTime openingTime;
    private LocalTime closingTime;

    public OpeningHours() {
    }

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

    public void setDayOfWeek(DayOfWeek dayOfWeek) {
        this.dayOfWeek = dayOfWeek;
    }

    public LocalTime getOpeningTime() {
        return openingTime;
    }

    public void setOpeningTime(LocalTime openingTime) {
        this.openingTime = openingTime;
    }

    public LocalTime getClosingTime() {
        return closingTime;
    }

    public void setClosingTime(LocalTime closingTime) {
        this.closingTime = closingTime;
    }
}
