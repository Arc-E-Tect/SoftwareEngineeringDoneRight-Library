package com.arc_e_tect.example.spring.configurationproperties.adapter.persistence;

import com.arc_e_tect.example.spring.configurationproperties.application.domain.model.Order;
import com.arc_e_tect.example.spring.configurationproperties.application.port.outbound.OrderPort;
import com.arc_e_tect.example.spring.configurationproperties.configuration.OrderProperties;

/**
 * Violation: the adapter takes the whole properties class, so it depends on the composition root
 * and sees every order setting, while it needs only the maximum number of open orders.
 */
public class OrderRepositoryAdapter implements OrderPort {

    private final int maximumOpenOrders;

    public OrderRepositoryAdapter(OrderProperties orderProperties) {
        this.maximumOpenOrders = orderProperties.maximumOpenOrders();
    }

    @Override
    public void save(Order order) {
        // Example persistence operation that honours maximumOpenOrders.
    }
}
