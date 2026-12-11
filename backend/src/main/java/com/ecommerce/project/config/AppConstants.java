package com.ecommerce.project.config;

/**
 * Application Constants
 *
 * Why & Where it is used:
 *   Defines global constants for default pagination indexes (page 0, size 10),
 *   sort directions ("asc"), and default sorting column fields.
 *
 * Imports & Key Dependencies:
 *   - Standalone constant definitions.
 *
 * Exports & Consumers:
 *   - CategoryController, ProductController, OrderController, AuthController.
 *
 * Project Impact:
 *   Guarantees uniform pagination defaults across all REST endpoints.
 */

public class AppConstants {
    public static final String PAGE_NUMBER = "0";
    public static final String PAGE_SIZE = "10";
    public static final String SORT_CATEGORIES_BY = "categoryId";
    public static final String SORT_PRODUCTS_BY = "productId";
    public static final String SORT_DIR = "asc";
    public static final String SORT_ORDERS_BY = "totalAmount";
    public static final String SORT_USERS_BY = "userId";
}
