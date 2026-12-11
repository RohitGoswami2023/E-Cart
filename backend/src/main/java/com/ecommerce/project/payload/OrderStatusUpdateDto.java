package com.ecommerce.project.payload;

/**
 * Order Status Update Request DTO
 *
 * Why & Where it is used:
 *   Inbound payload used by administrators and merchants to request order status transitions
 *   (e.g., Shipped, Delivered, Cancelled).
 *
 * Imports & Key Dependencies:
 *   - Lombok: @Data.
 *
 * Exports & Consumers:
 *   - OrderController (`/api/admin/orders/{id}/status`, `/api/seller/orders/{id}/status`), OrderServiceImpl.
 *
 * Project Impact:
 *   Transfers desired status transitions to be validated by the OrderStatus state machine.
 */

import lombok.Data;

@Data
public class OrderStatusUpdateDto {
    private String status;
}
