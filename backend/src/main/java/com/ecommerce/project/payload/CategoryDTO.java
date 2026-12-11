package com.ecommerce.project.payload;

/**
 * Category Data Transfer Object
 *
 * Why & Where it is used:
 *   Transfers product category metadata across administrative and public endpoints.
 *
 * Imports & Key Dependencies:
 *   - Lombok: @Data, @NoArgsConstructor, @AllArgsConstructor.
 *
 * Exports & Consumers:
 *   - CategoryController, CategoryService, CategoryResponse.
 *
 * Project Impact:
 *   Standardizes taxonomy representation between client and server layers.
 */

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CategoryDTO {
    private Long categoryId;
    private String categoryName;
}
