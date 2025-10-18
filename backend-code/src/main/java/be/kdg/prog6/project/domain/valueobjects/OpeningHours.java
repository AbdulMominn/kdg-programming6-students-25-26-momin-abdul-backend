package be.kdg.prog6.project.domain.valueobjects;

import java.time.DayOfWeek;
import java.time.LocalTime;
import java.util.HashMap;
import java.util.Map;

public class OpeningHours {

    // Map each day to an array of [openingTime, closingTime]
    private final Map<DayOfWeek, LocalTime[]> hours;

    // Constructor: empty by default
    public OpeningHours() {
        this.hours = new HashMap<>();
    }


    // Set opening hours for a specific day
    public void setHours(DayOfWeek day, LocalTime open, LocalTime close) {
        if (open.isAfter(close)) {
            throw new IllegalArgumentException("Opening time must be before closing time");
        }
        hours.put(day, new LocalTime[]{open, close});
    }

    public Map<DayOfWeek, LocalTime[]> getHours() {
        return hours;
    }

    // Get opening time for a day
    public LocalTime getOpen(DayOfWeek day) {
        LocalTime[] times = hours.get(day);
        return times != null ? times[0] : null;
    }

    public LocalTime getClose(DayOfWeek day) {
        LocalTime[] times = hours.get(day);
        return times != null ? times[1] : null;
    }

    public boolean isOpen(DayOfWeek day, LocalTime time) {
        LocalTime[] times = hours.get(day);
        if (times == null) return false;
        return !time.isBefore(times[0]) && !time.isAfter(times[1]);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (DayOfWeek day : DayOfWeek.values()) {
            LocalTime[] times = hours.get(day);
            if (times != null) {
                sb.append(day).append(": ").append(times[0]).append(" - ").append(times[1]).append("\n");
            } else {
                sb.append(day).append(": Closed\n");
            }
        }
        return sb.toString();
    }

    public static OpeningHours from(Map<String, String> map) {
        OpeningHours openingHours = new OpeningHours();

        for (Map.Entry<String, String> entry : map.entrySet()) {
            DayOfWeek day = DayOfWeek.valueOf(entry.getKey().toUpperCase());
            String value = entry.getValue().trim();

            if (value.equalsIgnoreCase("Closed")) {
                // Do not set hours for closed days
                continue;
            }

            String[] times = entry.getValue().split("-");
            if (times.length != 2) {
                throw new IllegalArgumentException("Invalid opening hours format for " + entry.getKey());
            }
            LocalTime open = LocalTime.parse(times[0].trim());
            LocalTime close = LocalTime.parse(times[1].trim());
            openingHours.setHours(day, open, close);
        }

        return openingHours;
    }

    public Map<String, String> toMap() {
        Map<String, String> map = new HashMap<>();
        for (DayOfWeek day : hours.keySet()) {
            LocalTime[] times = hours.get(day);
            if (times == null) {
                map.put(day.name(), "Closed");
            } else {
                map.put(day.name(), times[0] + "-" + times[1]);
            }
        }
        return map;
    }

}

