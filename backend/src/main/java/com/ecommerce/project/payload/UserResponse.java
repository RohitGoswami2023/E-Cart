package com.ecommerce.project.payload;

/**
 * Paginated User & Seller Response Envelope DTO
 *
 * Why & Where it is used:
 *   Wraps a paginated list of UserDTO objects for administrative vendor account review.
 *
 * Imports & Key Dependencies:
 *   - Domain DTO: UserDTO.
 *   - Lombok: @Data, @NoArgsConstructor, @AllArgsConstructor.
 *
 * Exports & Consumers:
 *   - AuthController (`/api/auth/sellers`), AuthServiceImpl.
 *
 * Project Impact:
 *   Provides structured pagination for vendor and user listings in administrative portals.
 */

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserResponse {
	
	private List<UserDTO> content;
	private Integer pageNumber;
	private Integer pageSize;
	private Long totalElements;
	private Integer totalPages;
	private boolean lastPage;
	
}
