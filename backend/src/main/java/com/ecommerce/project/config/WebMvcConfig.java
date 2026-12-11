package com.ecommerce.project.config;

/**
 * Spring Web MVC Static Resource Configuration
 *
 * Why & Where it is used:
 *   Registers local filesystem static resource handlers to serve uploaded product images
 *   via HTTP URL paths (`/images/**` mapped to `file:images/`).
 *
 * Imports & Key Dependencies:
 *   - Spring Web MVC: WebMvcConfigurer, ResourceHandlerRegistry.
 *
 * Exports & Consumers:
 *   - Serves uploaded product media directly to frontend client <img> tags.
 *
 * Project Impact:
 *   Connects stored filesystem images cleanly to public HTTP access.
 */

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebMvcConfig implements WebMvcConfigurer {
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        registry.addResourceHandler("/images/**").addResourceLocations("file:images/");
    }
}
