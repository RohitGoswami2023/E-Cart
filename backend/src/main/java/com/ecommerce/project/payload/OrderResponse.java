package com.ecommerce.project.payload;

/**
 * Paginated Order Response Envelope DTO
 *
 * Why & Where it is used:
 *   Wraps a paginated collection of OrderDTO items with pagination metadata for admin,
 *   seller, and customer order history views.
 *
 * Imports & Key Dependencies:
 *   - Domain DTO: OrderDTO.
 *   - Lombok: @Data, @NoArgsConstructor, @AllArgsConstructor.
 *
 * Exports & Consumers:
 *   - OrderController, OrderServiceImpl.
 *
 * Project Impact:
 *   Provides structured pagination for order tables across admin, seller, and buyer portals.
 */

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderResponse {
    private List<OrderDTO> content;
    private Integer pageNumber;
    private Integer pageSize;
    private Long totalElements;
    private Integer totalPages;
    private boolean lastPage;
}
