package com.ecommerce.project.payload;

/**
 * Paginated Product Catalog Response Envelope DTO
 *
 * Why & Where it is used:
 *   Wraps product search results and catalogue browsing queries with pagination metadata.
 *
 * Imports & Key Dependencies:
 *   - Domain DTO: ProductDTO.
 *   - Lombok: @Data, @NoArgsConstructor, @AllArgsConstructor.
 *
 * Exports & Consumers:
 *   - ProductController (`/api/public/products`, `/api/public/products/keyword/{kw}`), ProductServiceImpl.
 *
 * Project Impact:
 *   Guarantees structured pagination contracts for catalog browsing, capping max page size to 100.
 */

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductResponse {
    private List<ProductDTO> content;
    private Integer pageNumber;
    private Integer pageSize;
    private Long totalElements;
    private Integer totalPages;
    private boolean lastPage;
}
