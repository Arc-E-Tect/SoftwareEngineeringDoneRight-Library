package com.arc_e_tect.example.spring.namingconventions.application.service;

import com.arc_e_tect.example.spring.namingconventions.application.domain.model.Order;
import com.arc_e_tect.example.spring.namingconventions.application.port.inbound.OrderUseCase;
import com.arc_e_tect.example.spring.namingconventions.application.port.outbound.OrderPort;

public class OrderService implements OrderUseCase {

    private final OrderPort orderPort;

    public OrderService(OrderPort orderPort) {
        this.orderPort = orderPort;
    }

    @Override
    public void createOrder(String id) {
        orderPort.save(new Order(id));
    }
}
