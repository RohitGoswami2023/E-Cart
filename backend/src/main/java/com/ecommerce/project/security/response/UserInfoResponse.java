package com.ecommerce.project.security.response;

/**
 * Authenticated User Profile Response Payload
 *
 * Why & Where it is used:
 *   Returned after successful sign-in or via `/api/auth/user` introspection, delivering non-sensitive
 *   identity metadata (user ID, username, email, granted role names) to frontend clients.
 *
 * Imports & Key Dependencies:
 *   - Java Util: List.
 *
 * Exports & Consumers:
 *   - AuthController, AuthServiceImpl, AuthenticationResult.
 *
 * Project Impact:
 *   Enables client UI applications to tailor views by user role while keeping credential hashes private.
 */

import java.util.List;

public class UserInfoResponse {
    private Long id;
    private String jwtToken;
    private String username;
    private String email;
    private List<String> roles;

    public UserInfoResponse(Long id, String username, List<String> roles, String email, String jwtToken) {
        this.id = id;
        this.username = username;
        this.roles = roles;
        this.email = email;
        this.jwtToken = jwtToken;
    }

    public UserInfoResponse(Long id, String username, List<String> roles) {
        this.id = id;
        this.username = username;
        this.roles = roles;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getJwtToken() {
        return jwtToken;
    }

    public void setJwtToken(String jwtToken) {
        this.jwtToken = jwtToken;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public List<String> getRoles() {
        return roles;
    }

    public void setRoles(List<String> roles) {
        this.roles = roles;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}


