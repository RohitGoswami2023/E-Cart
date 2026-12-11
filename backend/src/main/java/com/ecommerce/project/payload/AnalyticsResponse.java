package com.ecommerce.project.payload;

/**
 * Platform Analytics Aggregation Response DTO
 *
 * Why & Where it is used:
 *   Transfers summarized business metrics (product catalog count, gross revenue, order volume)
 *   to administrative frontends.
 *
 * Imports & Key Dependencies:
 *   - Lombok: @Data, @NoArgsConstructor, @AllArgsConstructor.
 *
 * Exports & Consumers:
 *   - AnalyticsController (`/api/admin/app/analytics`), AnalyticsServiceImpl.
 *
 * Project Impact:
 *   Consolidates platform performance metrics into a lightweight summary payload.
 */

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AnalyticsResponse {
    private String productCount;
    private String totalRevenue;
    private String totalOrders;
}
