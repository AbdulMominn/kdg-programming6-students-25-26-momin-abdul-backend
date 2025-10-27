package be.kdg.prog6.project.restaurantmanagement.domain.valueobjects;

public class Address {
    private final String street;
    private final int postalCode;
    private final String city;
    private final String country;

    public Address(String street, int postalCode, String city, String country) {
        this.street = street;
        this.postalCode = postalCode;
        this.city = city;
        this.country = country;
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
}

