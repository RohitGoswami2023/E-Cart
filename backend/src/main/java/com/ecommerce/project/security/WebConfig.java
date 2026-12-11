package com.ecommerce.project.security;

/**
 * Cross-Origin Resource Sharing (CORS) Configuration
 *
 * Why & Where it is used:
 *   Configures Spring Web MVC CORS policies permitting credentialed browser requests (HTTP-only cookies)
 *   from trusted frontend origins configured via `frontend.url`.
 *
 * Imports & Key Dependencies:
 *   - Spring Web MVC: WebMvcConfigurer, CorsRegistry.
 *   - Configuration: `@Value("${frontend.url}")`.
 *
 * Exports & Consumers:
 *   - Applied globally across all Spring Web endpoints via WebSecurityConfig `.cors(...)`.
 *
 * Project Impact:
 *   Blocks unauthorized cross-origin web applications from making authenticated cookie-backed
 *   requests against the API while allowing the E-Cart frontend UI to operate smoothly.
 */

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Value("${frontend.url}")
    String frontEndUrl;

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**")
                .allowedOrigins("http://localhost:3000", frontEndUrl)
                .allowedMethods("GET","POST","PUT","DELETE","OPTIONS")
                .allowedHeaders("*")
                .allowCredentials(true);
    }
}
