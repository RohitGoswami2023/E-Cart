package com.ecommerce.project.payload;

/**
 * Stripe Payment Creation Request DTO
 *
 * Why & Where it is used:
 *   Inbound data structure passed to StripeService to initialize a Stripe PaymentIntent:
 *   specifies atomic amount (in cents), currency, billing email, address, description, and metadata.
 *
 * Imports & Key Dependencies:
 *   - Domain Entity: Address.
 *   - Lombok: @Data.
 *
 * Exports & Consumers:
 *   - OrderController (`/api/order/stripe-client-secret`), StripeService, StripeServiceImpl.
 *
 * Project Impact:
 *   Ensures metadata (including idempotency keys and item counts) is properly passed to Stripe.
 */

import com.ecommerce.project.model.Address;
import lombok.Data;

import java.util.Map;

@Data
public class StripePaymentDto {
    private Long amount;
    private String currency;
    private String email;
    private String name;
    private Address address;
    private String description;
    private Map<String, String> metadata;
}
