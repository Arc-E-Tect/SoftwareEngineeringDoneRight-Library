package com.arc_e_tect.fixtures.compliant.configuration;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties("orders")
public record OrderProperties(int maximumOpenOrders, Limits limits) {

    /**
     * Nested settings; resides in the configuration package together with its enclosing properties class.
     */
    public record Limits(int perCustomer) {
    }
}
