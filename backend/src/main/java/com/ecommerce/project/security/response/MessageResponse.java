package com.ecommerce.project.security.response;

/**
 * Authentication Status Message Response Payload
 *
 * Why & Where it is used:
 *   Lightweight wrapper returning textual confirmation or error messages for auth endpoints
 *   (e.g., successful registration, logout acknowledgment, duplicate email notices).
 *
 * Imports & Key Dependencies:
 *   - Pure POJO.
 *
 * Exports & Consumers:
 *   - AuthController, AuthServiceImpl.
 *
 * Project Impact:
 *   Provides consistent JSON feedback on user registration and signout operations.
 */

public class MessageResponse {
    private String message;

    public MessageResponse(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}