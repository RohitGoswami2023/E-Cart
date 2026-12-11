package com.ecommerce.project.payload;

/**
 * Shopping Cart DTO
 *
 * Why & Where it is used:
 *   Transfers shopping cart details to the client: cart ID, current recalculated total price,
 *   and list of ProductDTO entries.
 *
 * Imports & Key Dependencies:
 *   - Domain DTOs: ProductDTO.
 *   - Lombok: @Data, @NoArgsConstructor, @AllArgsConstructor.
 *
 * Exports & Consumers:
 *   - CartController, CartServiceImpl, Frontend Cart components.
 *
 * Project Impact:
 *   Delivers recalculated shopping cart values to the user interface.
 */

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CartDTO {
    private Long cartId;
    private Double totalPrice = 0.0;
    private List<ProductDTO> products = new ArrayList<>();
}
