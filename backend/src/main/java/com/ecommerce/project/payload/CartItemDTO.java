package com.ecommerce.project.payload;

/**
 * Cart Line Item Mutation DTO
 *
 * Why & Where it is used:
 *   Transfers simple product item ID and quantity pairings during cart synchronization or batch additions.
 *
 * Imports & Key Dependencies:
 *   - Lombok: @Data, @NoArgsConstructor, @AllArgsConstructor.
 *
 * Exports & Consumers:
 *   - CartController, CartService.
 *
 * Project Impact:
 *   Lightweight payload for adding or syncing product quantities into active carts.
 */

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CartItemDTO {
    private Long productId;
    private Integer quantity;
}
