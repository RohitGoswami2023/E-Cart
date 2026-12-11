package com.ecommerce.project.security.request;

/**
 * Login Credentials Request Payload
 *
 * Why & Where it is used:
 *   Inbound DTO binding username and plaintext password submitted to the `/api/auth/signin` endpoint.
 *
 * Imports & Key Dependencies:
 *   - Jakarta Validation: @NotBlank constraints on credentials.
 *
 * Exports & Consumers:
 *   - AuthController, AuthServiceImpl.
 *
 * Project Impact:
 *   Enforces non-empty credential payloads before passing them to Spring Security's AuthenticationManager.
 */

import jakarta.validation.constraints.NotBlank;

public class LoginRequest {
    @NotBlank
    private String username;

    @NotBlank
    private String password;

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
