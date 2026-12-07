package com.arc_e_tect.example.spring.configurationproperties.configuration;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties("orders")
public record OrderProperties(int maximumOpenOrders, String archiveLocation) {
}
