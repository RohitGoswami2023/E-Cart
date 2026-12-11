package com.ecommerce.project.exceptions;

/**
 * Standard Application Business API Exception
 *
 * Why & Where it is used:
 *   Thrown when an API request violates business logic rules, such as insufficient stock,
 *   unsupported payment methods, payment tampering, or invalid state transitions.
 *
 * Imports & Key Dependencies:
 *   - Core Java: RuntimeException.
 *
 * Exports & Consumers:
 *   - Controllers and Services: OrderServiceImpl, CartServiceImpl, FileServiceImpl, ProductServiceImpl.
 *   - Handled globally by MyGlobalExceptionHandler.
 *
 * Project Impact:
 *   Standardizes business validation error propagation, converting domain failures into HTTP 400 Bad Request responses.
 */

public class APIException extends RuntimeException {
    private static final long serialVersionUID = 1L;

    public APIException() {
    }

    public APIException(String message) {
        super(message);
    }
}
