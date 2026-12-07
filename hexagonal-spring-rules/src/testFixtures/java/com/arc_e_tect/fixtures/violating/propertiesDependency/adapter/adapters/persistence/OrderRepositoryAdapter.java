package com.arc_e_tect.fixtures.violating.propertiesDependency.adapter.adapters.persistence;

import com.arc_e_tect.fixtures.violating.propertiesDependency.adapter.configuration.OrderProperties;

/**
 * Violates the properties-dependency rule: the outbound adapter takes the whole properties class
 * instead of the plain value it needs.
 */
public class OrderRepositoryAdapter {

    private final int maximumOpenOrders;

    public OrderRepositoryAdapter(OrderProperties orderProperties) {
        this.maximumOpenOrders = orderProperties.maximumOpenOrders();
    }
}
