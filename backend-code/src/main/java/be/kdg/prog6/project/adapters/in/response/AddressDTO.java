package be.kdg.prog6.project.adapters.in.response;

import be.kdg.prog6.project.domain.valueobjects.Address;

public record AddressDTO(
        String street,
        String city,
        int postalCode,
        String country
) {

}
