package com.arc_e_tect.example.spring.namingconventions.configuration;

import com.arc_e_tect.example.spring.namingconventions.adapter.persistence.OrderPersistence;
import com.arc_e_tect.example.spring.namingconventions.application.port.inbound.OrderUseCase;
import com.arc_e_tect.example.spring.namingconventions.application.port.outbound.OrderPort;
import com.arc_e_tect.example.spring.namingconventions.application.service.OrderService;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Violation: wires the application, but carries neither the {@code Configuration} nor the {@code Properties} suffix.
 */
@Configuration
@EnableConfigurationProperties({OrderProperties.class, MailConfiguration.class})
public class OrderWiring {

    @Bean
    OrderPort orderPort() {
        return new OrderPersistence();
    }

    @Bean
    OrderUseCase orderUseCase(OrderPort orderPort) {
        return new OrderService(orderPort);
    }
}
