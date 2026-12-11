package com.ecommerce.project.service;

/**
 * Spring Test Configuration for FakeStripeService
 *
 * Why & Where it is used:
 *   Provides a `@Primary` StripeService bean backed by FakeStripeService during JUnit runs,
 *   overriding StripeServiceImpl cleanly without requiring profile-specific code in production.
 *
 * Imports & Key Dependencies:
 *   - Spring Boot Test: @TestConfiguration, @Bean, @Primary.
 *
 * Exports & Consumers:
 *   - Imported via `@Import(FakeStripeTestConfig.class)` in SagaCompensatingActionTest and BbdFlashSaleSimulationTest.
 *
 * Project Impact:
 *   Isolates critical transaction and concurrency tests from external Stripe cloud dependencies.
 */

import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Primary;

@TestConfiguration
public class FakeStripeTestConfig {

    @Bean
    @Primary
    public FakeStripeService fakeStripeService() {
        return new FakeStripeService();
    }
}

