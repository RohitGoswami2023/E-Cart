package com.ecommerce.project.payload;

/**
 * Generic API Operation Response DTO
 *
 * Why & Where it is used:
 *   Wraps standard success/failure messaging and status flags for simple state modifications.
 *
 * Imports & Key Dependencies:
 *   - Lombok: @Data, @NoArgsConstructor, @AllArgsConstructor.
 *
 * Exports & Consumers:
 *   - CartController, ProductController, MyGlobalExceptionHandler.
 *
 * Project Impact:
 *   Provides consistent response formatting for basic acknowledgments and error messages.
 */

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class APIResponse {
    public String message;
    private boolean status;
}
