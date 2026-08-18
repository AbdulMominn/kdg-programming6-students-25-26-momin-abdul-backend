package be.kdg.prog6.project.restaurantmanagement.adapter.in.response;

public record AddressDTO(
        String street,
        String city,
        int postalCode,
        String country,
        Double latitude,
        Double longitude
) {

}
