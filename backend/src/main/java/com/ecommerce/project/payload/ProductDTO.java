package com.ecommerce.project.payload;

/**
 * Product Item Data Transfer Object
 *
 * Why & Where it is used:
 *   Represents product catalog items across store endpoints: storefront listings, search results,
 *   shopping cart lines, and vendor inventory creation forms.
 *
 * Imports & Key Dependencies:
 *   - Lombok: @Data, @NoArgsConstructor, @AllArgsConstructor.
 *
 * Exports & Consumers:
 *   - ProductController, ProductServiceImpl, CartDTO, OrderItemDTO, ProductResponse.
 *
 * Project Impact:
 *   Standardizes product catalog attributes transferred across the system.
 */

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductDTO {
    private Long productId;
    private String productName;
    private String image;
    private String description;
    private Integer quantity;
    private double price;
    private double discount;
    private double specialPrice;
}
