package com.ecommerce.project.security.request;

/**
 * User Registration Request Payload
 *
 * Why & Where it is used:
 *   Inbound DTO accepting username, email, optional role hints, and password for customer registration
 *   (`/api/auth/signup`). Even if a caller supplies `role` (e.g., `["ADMIN"]`), `AuthServiceImpl.register`
 *   ignores it and always assigns `ROLE_USER`.
 *
 * Imports & Key Dependencies:
 *   - Jakarta Validation: @NotBlank, @Size, @Email constraints.
 *   - Java Util: Set.
 *   - Lombok: @Data.
 *
 * Exports & Consumers:
 *   - AuthController, AuthServiceImpl, SecurityTests.
 *
 * Project Impact:
 *   Provides structured validation for user onboarding while `AuthServiceImpl` enforces privilege-escalation defense.
 */

import java.util.Set;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class SignupRequest {

    @NotBlank
    @Size(min = 3, max = 20)
    private String username;

    @NotBlank
    @Size(max = 50)
    @Email
    private String email;

    private Set<String> role;

    @NotBlank
    @Size(min = 6, max = 40)
    private String password;

    public Set<String> getRole() {
        return this.role;
    }

    public void setRole(Set<String> role) {
        this.role = role;
    }
}
