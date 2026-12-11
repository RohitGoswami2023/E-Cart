package com.ecommerce.project.exceptions;

/**
 * Resource Not Found Exception
 *
 * Why & Where it is used:
 *   Thrown when an entity lookup fails by ID or unique key (e.g., Product, Category, Cart, Order, Address),
 *   or when IDOR ownership verification deliberately hides another tenant's resource.
 *
 * Imports & Key Dependencies:
 *   - Core Java: RuntimeException.
 *
 * Exports & Consumers:
 *   - AddressServiceImpl, CartServiceImpl, CategoryServiceImpl, OrderServiceImpl, ProductServiceImpl.
 *   - Handled globally by MyGlobalExceptionHandler (mapped to HTTP 404 Not Found).
 *
 * Project Impact:
 *   Ensures clean HTTP 404 responses for missing records and eliminates IDOR information disclosure.
 */

public class ResourceNotFoundException extends RuntimeException {
    String resourceName;
    String field;
    String fieldName;
    Long fieldId;

    public ResourceNotFoundException() {
    }

    public ResourceNotFoundException(String resourceName, String field, String fieldName) {
        super(String.format("%s not found with %s: %s", resourceName, field, fieldName));
        this.resourceName = resourceName;
        this.field = field;
        this.fieldName = fieldName;
    }

    public ResourceNotFoundException(String resourceName, String field, Long fieldId) {
        super(String.format("%s not found with %s: %d", resourceName, field, fieldId));
        this.resourceName = resourceName;
        this.field = field;
        this.fieldId = fieldId;
    }
}
