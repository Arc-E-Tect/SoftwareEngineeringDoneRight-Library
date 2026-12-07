package com.arc_e_tect.example.spring.namingconventions.configuration;

import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * Compliant: a {@code @ConfigurationProperties} class ending with {@code Properties}.
 */
@ConfigurationProperties("orders")
public record OrderProperties(int maximumOpenOrders) {
}
