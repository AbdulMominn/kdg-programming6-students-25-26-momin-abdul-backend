package be.kdg.prog6.project.restaurantmanagement.domain.valueobjects;

import be.kdg.prog6.project.ordermanagement.domain.Coordinates;

public class Address {
    private final String street;
    private final int postalCode;
    private final String city;
    private final String country;
    private final Double latitude;
    private final Double longitude;


    public Address(String street, int postalCode, String city, String country, Double latitude, Double longitude) {
        this.street = street;
        this.postalCode = postalCode;
        this.city = city;
        this.country = country;
        this.latitude = latitude;
        this.longitude = longitude;
    }
    // getters only (immutable)

    public String getStreet() {
        return street;
    }


    public int getPostalCode() {
        return postalCode;
    }

    public String getCity() {
        return city;
    }

    public String getCountry() {
        return country;
    }

    public Double getLatitude() {
        return latitude;
    }

    public Double getLongitude() {
        return longitude;
    }

    public Coordinates toCoordinates() {
        if (latitude == null || longitude == null) {
            throw new IllegalStateException("Restaurant coordinates not set");
        }
        return new Coordinates(latitude, longitude);
    }
}

