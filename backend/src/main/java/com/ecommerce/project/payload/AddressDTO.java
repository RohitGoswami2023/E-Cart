package com.ecommerce.project.payload;

/**
 * Address Data Transfer Object (DTO)
 *
 * Why & Where it is used:
 *   Transfers physical address details across HTTP boundaries without exposing internal entity relationships.
 *
 * Imports & Key Dependencies:
 *   - Lombok: @Data, @NoArgsConstructor, @AllArgsConstructor.
 *
 * Exports & Consumers:
 *   - AddressController: Request body payload for creating and updating addresses.
 *   - AddressServiceImpl: Mapped to and from Address entity via ModelMapper.
 *
 * Project Impact:
 *   Decouples the persistence model from client-facing JSON contracts, preventing over-posting attacks.
 */

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AddressDTO {
    private Long addressId;
    private String street;
    private String buildingName;
    private String city;
    private String state;
    private String country;
    private String pincode;
}
