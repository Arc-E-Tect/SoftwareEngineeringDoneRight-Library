package com.arc_e_tect.fixtures.violating.propertiesDependency.domainService.configuration;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties("orders")
public record OrderProperties(int maximumOpenOrders) {
}
