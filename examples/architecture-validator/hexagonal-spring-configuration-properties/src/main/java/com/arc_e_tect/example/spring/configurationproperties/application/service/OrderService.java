package com.arc_e_tect.example.spring.configurationproperties.application.service;

import com.arc_e_tect.example.spring.configurationproperties.application.domain.model.Order;
import com.arc_e_tect.example.spring.configurationproperties.application.port.inbound.CreateOrderUseCase;
import com.arc_e_tect.example.spring.configurationproperties.application.port.outbound.OrderPort;

public class OrderService implements CreateOrderUseCase {

    private final OrderPort orderPort;

    public OrderService(OrderPort orderPort) {
        this.orderPort = orderPort;
    }

    @Override
    public void createOrder(String id) {
        orderPort.save(new Order(id));
    }
}
