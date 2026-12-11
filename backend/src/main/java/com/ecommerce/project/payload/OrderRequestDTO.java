package com.ecommerce.project.payload;

/**
 * Order Placement Submission Request DTO
 *
 * Why & Where it is used:
 *   Inbound payload sent by the frontend checkout form to submit an order:
 *   shipping destination address ID, payment method, gateway transaction ID, status, and message.
 *
 * Imports & Key Dependencies:
 *   - Lombok: @Data, @NoArgsConstructor, @AllArgsConstructor.
 *
 * Exports & Consumers:
 *   - OrderController (`/api/order/users/payments/{paymentMethod}`), OrderServiceImpl.
 *
 * Project Impact:
 *   Carries essential gateway references and shipping targets into the checkout transaction engine.
 */

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderRequestDTO {
    private Long addressId;
    private String paymentMethod;
    private String pgName;
    private String pgPaymentId;
    private String pgStatus;
    private String pgResponseMessage;
}
