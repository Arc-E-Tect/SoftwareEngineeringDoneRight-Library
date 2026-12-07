package com.arc_e_tect.fixtures.violating.propertiesDependency.domainService.application.service;

import com.arc_e_tect.fixtures.violating.propertiesDependency.domainService.configuration.OrderProperties;

/**
 * Violates the properties-dependency rule: the domain service depends on the composition root's properties class.
 */
public class OrderPolicyService {

    private final OrderProperties orderProperties;

    public OrderPolicyService(OrderProperties orderProperties) {
        this.orderProperties = orderProperties;
    }

    public boolean allowsAnotherOrder(int openOrders) {
        return openOrders < orderProperties.maximumOpenOrders();
    }
}
