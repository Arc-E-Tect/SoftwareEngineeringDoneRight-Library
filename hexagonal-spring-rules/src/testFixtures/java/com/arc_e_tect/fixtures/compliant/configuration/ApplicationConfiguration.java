package com.arc_e_tect.fixtures.compliant.configuration;

import com.arc_e_tect.fixtures.compliant.adapters.persistence.OrderStoreRepositoryAdapter;
import com.arc_e_tect.fixtures.compliant.application.port.outbound.OrderStorePort;
import com.arc_e_tect.fixtures.compliant.application.service.CreateOrderService;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableConfigurationProperties(OrderProperties.class)
public class ApplicationConfiguration {

    /**
     * Reads the properties class and passes only the plain value the adapter needs.
     */
    public OrderStorePort orderStorePort(OrderProperties orderProperties) {
        return new OrderStoreRepositoryAdapter(orderProperties.maximumOpenOrders());
    }

    public CreateOrderService createOrderService(OrderStorePort orderStorePort) {
        return new CreateOrderService(orderStorePort);
    }
}
