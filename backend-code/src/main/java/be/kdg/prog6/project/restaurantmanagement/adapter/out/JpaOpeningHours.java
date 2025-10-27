package be.kdg.prog6.project.restaurantmanagement.adapter.out;

import be.kdg.prog6.project.restaurantmanagement.domain.valueobjects.OpeningHours;
import jakarta.persistence.Embeddable;

import java.time.DayOfWeek;
import java.time.LocalTime;

@Embeddable
public class JpaOpeningHours {

    private String monday;
    private String tuesday;
    private String wednesday;
    private String thursday;
    private String friday;
    private String saturday;
    private String sunday;

    // Protected default constructor for JPA
    protected JpaOpeningHours() {}

    public JpaOpeningHours(String monday, String tuesday, String wednesday,
                           String thursday, String friday, String saturday, String sunday) {
        this.monday = monday;
        this.tuesday = tuesday;
        this.wednesday = wednesday;
        this.thursday = thursday;
        this.friday = friday;
        this.saturday = saturday;
        this.sunday = sunday;
    }

    // Getters and setters
    public String getMonday() { return monday; }
    public void setMonday(String monday) { this.monday = monday; }

    public String getTuesday() { return tuesday; }
    public void setTuesday(String tuesday) { this.tuesday = tuesday; }

    public String getWednesday() { return wednesday; }
    public void setWednesday(String wednesday) { this.wednesday = wednesday; }

    public String getThursday() { return thursday; }
    public void setThursday(String thursday) { this.thursday = thursday; }

    public String getFriday() { return friday; }
    public void setFriday(String friday) { this.friday = friday; }

    public String getSaturday() { return saturday; }
    public void setSaturday(String saturday) { this.saturday = saturday; }

    public String getSunday() { return sunday; }
    public void setSunday(String sunday) { this.sunday = sunday; }

    @Override
    public String toString() {
        return "Mon: " + monday + ", Tue: " + tuesday + ", Wed: " + wednesday +
                ", Thu: " + thursday + ", Fri: " + friday + ", Sat: " + saturday +
                ", Sun: " + sunday;
    }

    // Converter from domain OpeningHours to JPA
    public static JpaOpeningHours fromDomain(OpeningHours oh) {
        return new JpaOpeningHours(
                format(oh.getOpen(DayOfWeek.MONDAY), oh.getClose(DayOfWeek.MONDAY)),
                format(oh.getOpen(DayOfWeek.TUESDAY), oh.getClose(DayOfWeek.TUESDAY)),
                format(oh.getOpen(DayOfWeek.WEDNESDAY), oh.getClose(DayOfWeek.WEDNESDAY)),
                format(oh.getOpen(DayOfWeek.THURSDAY), oh.getClose(DayOfWeek.THURSDAY)),
                format(oh.getOpen(DayOfWeek.FRIDAY), oh.getClose(DayOfWeek.FRIDAY)),
                format(oh.getOpen(DayOfWeek.SATURDAY), oh.getClose(DayOfWeek.SATURDAY)),
                format(oh.getOpen(DayOfWeek.SUNDAY), oh.getClose(DayOfWeek.SUNDAY))
        );
    }

    private static String format(LocalTime open, LocalTime close) {
        if (open == null || close == null) return "Closed";
        return open + "-" + close;
    }

    // Converter back to domain
    public OpeningHours toDomain() {
        OpeningHours oh = new OpeningHours();
        oh.setHours(DayOfWeek.MONDAY, parse(monday)[0], parse(monday)[1]);
        oh.setHours(DayOfWeek.TUESDAY, parse(tuesday)[0], parse(tuesday)[1]);
        oh.setHours(DayOfWeek.WEDNESDAY, parse(wednesday)[0], parse(wednesday)[1]);
        oh.setHours(DayOfWeek.THURSDAY, parse(thursday)[0], parse(thursday)[1]);
        oh.setHours(DayOfWeek.FRIDAY, parse(friday)[0], parse(friday)[1]);
        oh.setHours(DayOfWeek.SATURDAY, parse(saturday)[0], parse(saturday)[1]);
        oh.setHours(DayOfWeek.SUNDAY, parse(sunday)[0], parse(sunday)[1]);
        return oh;
    }

    private LocalTime[] parse(String s) {
        if (s == null || s.equalsIgnoreCase("Closed")) return null;
        String[] parts = s.split("-");
        return new LocalTime[]{LocalTime.parse(parts[0]), LocalTime.parse(parts[1])};
    }
}
