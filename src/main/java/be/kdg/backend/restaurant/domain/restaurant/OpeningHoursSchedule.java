package be.kdg.backend.restaurant.domain.restaurant;

import java.time.DayOfWeek;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Represents a restaurant's weekly opening hours schedule
 * Supports multiple time slots per day
 */
public class OpeningHoursSchedule {

    private final Map<DayOfWeek, List<OpeningHours>> weeklySchedule;

    public OpeningHoursSchedule() {
        this.weeklySchedule = new EnumMap<>(DayOfWeek.class);
        // Initialize with empty lists for each day
        for (DayOfWeek day : DayOfWeek.values()) {
            weeklySchedule.put(day, new ArrayList<>());
        }
    }

    public OpeningHoursSchedule(List<OpeningHours> hours) {
        this();
        for (OpeningHours hour : hours) {
            addOpeningHours(hour);
        }
    }

    /**
     * Add opening hours for a specific day
     */
    public void addOpeningHours(OpeningHours hours) {
        weeklySchedule.get(hours.getDayOfWeek()).add(hours);
    }

    /**
     * Check if restaurant is open at given date/time according to schedule
     */
    public boolean isOpenAt(LocalDateTime dateTime) {
        DayOfWeek day = dateTime.getDayOfWeek();
        List<OpeningHours> hoursForDay = weeklySchedule.get(day);

        if (hoursForDay == null || hoursForDay.isEmpty()) {
            return false; // Closed on this day
        }

        return hoursForDay.stream()
                .anyMatch(hours -> hours.isOpenAt(dateTime));
    }

    /**
     * Get all opening hours for a specific day
     */
    public List<OpeningHours> getHoursForDay(DayOfWeek day) {
        return new ArrayList<>(weeklySchedule.getOrDefault(day, Collections.emptyList()));
    }

    /**
     * Get all opening hours as a flat list
     */
    public List<OpeningHours> getAllHours() {
        return weeklySchedule.values().stream()
                .flatMap(List::stream)
                .collect(Collectors.toList());
    }

    /**
     * Check if restaurant is closed on a specific day
     */
    public boolean isClosedOnDay(DayOfWeek day) {
        List<OpeningHours> hours = weeklySchedule.get(day);
        return hours == null || hours.isEmpty();
    }

    public Map<DayOfWeek, List<OpeningHours>> getWeeklySchedule() {
        return new EnumMap<>(weeklySchedule);
    }
}
