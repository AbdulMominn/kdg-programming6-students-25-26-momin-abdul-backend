package be.kdg.prog6.project.restaurantmanagement.adapter.out;

import jakarta.persistence.Embeddable;

@Embeddable
public class JpaAddress {
    private String street;
    private int postalCode;
    private String city;
    private String country;
    private Double latitude;
    private Double longitude;


    // CONSTRUCTORS
    protected JpaAddress() {}


    public JpaAddress(String street, int postalCode, String city, String country, Double latitude, Double longitude) {
        this.street = street;
        this.postalCode = postalCode;
        this.city = city;
        this.country = country;
        this.latitude = latitude;
        this.longitude = longitude;
    }

    // getters and setters
    public String getStreet() {
        return street;
    }

    public void setStreet(String street) {
        this.street = street;
    }

    public int getPostalCode() {
        return postalCode;
    }

    public void setPostalCode(int postalCode) {
        this.postalCode = postalCode;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public Double getLatitude() {
        return latitude;
    }

    public void setLatitude(Double latitude) {
        this.latitude = latitude;
    }

    public Double getLongitude() {
        return longitude;
    }

    public void setLongitude(Double longitude) {
        this.longitude = longitude;
    }
}
