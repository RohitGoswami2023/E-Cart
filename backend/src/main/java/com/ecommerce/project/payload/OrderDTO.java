package com.ecommerce.project.payload;

/**
 * Customer Order Data Transfer Object
 *
 * Why & Where it is used:
 *   Encapsulates complete purchase order details returned to clients and services
 *   (order ID, purchaser email, ordered items list, date, payment snapshot, total, and status).
 *
 * Imports & Key Dependencies:
 *   - Domain DTOs: OrderItemDTO, PaymentDTO.
 *   - Lombok: @Data, @NoArgsConstructor, @AllArgsConstructor.
 *
 * Exports & Consumers:
 *   - OrderController, OrderServiceImpl, OrderResponse, Frontend checkout receipts.
 *
 * Project Impact:
 *   Primary client-facing contract for order confirmations and order history tracking.
 */

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderDTO {
    private Long orderId;
    private String email;
    private List<OrderItemDTO> orderItems;
    private LocalDate orderDate;
    private PaymentDTO payment;
    private Double totalAmount;
    private String orderStatus;
    private Long addressId;
}
