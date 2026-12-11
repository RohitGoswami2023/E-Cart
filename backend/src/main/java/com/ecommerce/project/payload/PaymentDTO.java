package com.ecommerce.project.payload;

/**
 * Payment Transaction Record DTO
 *
 * Why & Where it is used:
 *   Transfers payment gateway settlement details embedded within OrderDTO responses.
 *
 * Imports & Key Dependencies:
 *   - Lombok: @Data, @NoArgsConstructor, @AllArgsConstructor.
 *
 * Exports & Consumers:
 *   - OrderDTO, OrderServiceImpl.
 *
 * Project Impact:
 *   Communicates payment transaction status and external gateway identifiers without leaking raw card details.
 */

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PaymentDTO {
    private Long paymentId;
    private String paymentMethod;
    private String pgPaymentId;
    private String pgStatus;
    private String pgResponseMessage;
    private String pgName;
}
