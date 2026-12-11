package com.ecommerce.project.payload;

/**
 * User Profile & Merchant Account Data Transfer Object
 *
 * Why & Where it is used:
 *   Transfers user profile details across administrative management APIs, safe from credential leakage
 *   (omits hashed password fields entirely).
 *
 * Imports & Key Dependencies:
 *   - Domain Models: Role.
 *   - Domain DTOs: AddressDTO, CartDTO.
 *   - Lombok: @Data, @NoArgsConstructor, @AllArgsConstructor.
 *
 * Exports & Consumers:
 *   - AuthController, AuthServiceImpl, UserResponse.
 *
 * Project Impact:
 *   Prevents accidental exposure of password hashes or internal entity audit timestamps.
 */

import com.ecommerce.project.model.Role;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.HashSet;
import java.util.Set;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserDTO {
    private Long userId;
    private String username;
    private String email;
    private Set<Role> roles = new HashSet<>();
    private AddressDTO address;
    private CartDTO cart;
}
