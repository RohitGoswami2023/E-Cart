package com.ecommerce.project.payload;

/**
 * Authentication Result Internal DTO
 *
 * Why & Where it is used:
 *   Pairs the authenticated customer profile payload with the generated HTTP-only JWT ResponseCookie
 *   returned by AuthServiceImpl to AuthController.
 *
 * Imports & Key Dependencies:
 *   - Security Response: UserInfoResponse.
 *   - Spring Web: ResponseCookie.
 *
 * Exports & Consumers:
 *   - AuthServiceImpl, AuthController.
 *
 * Project Impact:
 *   Enables clean separation of cookie header generation from JSON response serialization.
 */

import com.ecommerce.project.security.response.UserInfoResponse;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.http.ResponseCookie;

@Data
@AllArgsConstructor
public class AuthenticationResult {
    private final UserInfoResponse response;
    private final ResponseCookie jwtCookie;
}
