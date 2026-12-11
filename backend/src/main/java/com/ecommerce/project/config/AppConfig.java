package com.ecommerce.project.config;

/**
 * Application Core Beans Configuration
 *
 * Why & Where it is used:
 *   Configures system-wide utility beans, including the ModelMapper instance used for DTO/Entity transformations.
 *
 * Imports & Key Dependencies:
 *   - ModelMapper library: ModelMapper.
 *   - Spring Context: @Configuration, @Bean.
 *
 * Exports & Consumers:
 *   - Injected into AddressServiceImpl, CartServiceImpl, CategoryServiceImpl, OrderServiceImpl, ProductServiceImpl.
 *
 * Project Impact:
 *   Supplies the central object-mapping engine for entity-to-DTO conversion.
 */

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean
    public ModelMapper modelMapper(){
        return new ModelMapper();
    }
}
