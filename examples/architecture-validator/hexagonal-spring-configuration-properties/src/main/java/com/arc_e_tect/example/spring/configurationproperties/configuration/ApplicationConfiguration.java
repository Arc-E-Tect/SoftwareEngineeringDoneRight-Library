package com.arc_e_tect.example.spring.configurationproperties.configuration;

import com.arc_e_tect.example.spring.configurationproperties.adapter.persistence.OrderRepositoryAdapter;
import com.arc_e_tect.example.spring.configurationproperties.application.port.inbound.CreateOrderUseCase;
import com.arc_e_tect.example.spring.configurationproperties.application.port.outbound.OrderPort;
import com.arc_e_tect.example.spring.configurationproperties.application.service.OrderService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * The composition root: the only place that reads {@link OrderProperties}.
 */
@Configuration
public class ApplicationConfiguration {

    @Bean
    OrderPort orderPort(OrderProperties orderProperties) {
        return new OrderRepositoryAdapter(orderProperties);
    }

    @Bean
    CreateOrderUseCase createOrderUseCase(OrderPort orderPort) {
        return new OrderService(orderPort);
    }
}
