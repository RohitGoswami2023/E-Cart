package com.ecommerce.project.payload;

/**
 * Paginated Category Response Envelope DTO
 *
 * Why & Where it is used:
 *   Wraps a paginated collection of CategoryDTO items alongside pagination metadata
 *   (pageNumber, pageSize, totalElements, totalPages, lastPage).
 *
 * Imports & Key Dependencies:
 *   - Lombok: @Data, @NoArgsConstructor, @AllArgsConstructor.
 *
 * Exports & Consumers:
 *   - CategoryController (`/api/public/categories`), CategoryServiceImpl.
 *
 * Project Impact:
 *   Guarantees structured pagination contracts for catalog category browsing.
 */

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CategoryResponse {
    private List<CategoryDTO> content;
    private Integer pageNumber;
    private Integer pageSize;
    private Long totalElements;
    private Integer totalPages;
    private boolean lastPage;
}
