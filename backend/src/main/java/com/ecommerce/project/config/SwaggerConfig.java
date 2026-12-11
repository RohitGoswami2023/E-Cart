package com.ecommerce.project.config;

/**
 * OpenAPI / Swagger Documentation Configuration
 *
 * Why & Where it is used:
 *   Configures the OpenAPI v3 specification generator and Swagger UI interface (`/swagger-ui/index.html`),
 *   including JWT Bearer authentication headers in the Swagger interactive test console.
 *
 * Imports & Key Dependencies:
 *   - Springdoc / Swagger OpenAPI models: OpenAPI, Info, Contact, SecurityScheme, SecurityRequirement.
 *
 * Exports & Consumers:
 *   - Serves API interactive testing documentation on `/swagger-ui/index.html` and raw JSON on `/v3/api-docs`.
 *
 * Project Impact:
 *   Enables developers and technical reviewers to test every secured endpoint directly from the browser.
 */

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.ExternalDocumentation;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        SecurityScheme bearerScheme = new SecurityScheme()
                .type(SecurityScheme.Type.HTTP)
                .scheme("bearer")
                .bearerFormat("JWT")
                .description("JWT Bearer Token");

        SecurityRequirement bearerRequirement = new SecurityRequirement()
                .addList("Bearer Authentication");

        return new OpenAPI()
                .info(new Info()
                        .title("Spring Boot eCommerce API")
                        .version("1.0")
                        .description("This is a Spring Boot Project for eCommerce")
                        .license(new License().name("Our License Link").url("http://embarkx.com"))
                        .contact(new Contact()
                                .name("Faisal Memon")
                                .email("faisal@embarkx.com")
                                .url("https://github.com/EmbarkxOfficial")))
                .externalDocs(new ExternalDocumentation()
                        .description("Project Documentation")
                        .url("http://embarkx.com"))
                .components(new Components()
                        .addSecuritySchemes("Bearer Authentication", bearerScheme))
                .addSecurityItem(bearerRequirement);
    }
}
