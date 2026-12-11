package com.ecommerce.project.payload;

/**
 * Order Line Item Data Transfer Object
 *
 * Why & Where it is used:
 *   Represents an individual product purchase within an OrderDTO, containing the purchased product snapshot,
 *   quantity bought, discount applied, and the locked-in ordered price.
 *
 * Imports & Key Dependencies:
 *   - Domain DTO: ProductDTO.
 *   - Lombok: @Data, @NoArgsConstructor, @AllArgsConstructor.
 *
 * Exports & Consumers:
 *   - OrderDTO, OrderServiceImpl.
 *
 * Project Impact:
 *   Preserves and communicates historical transaction pricing to buyers and sellers.
 */

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderItemDTO {
    private Long orderItemId;
    private ProductDTO product;
    private Integer quantity;
    private double discount;
    private double orderedProductPrice;
}
