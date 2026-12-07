package com.arc_e_tect.example.spring.namingconventions.application.port.outbound;

import com.arc_e_tect.example.spring.namingconventions.application.domain.model.Order;

public interface OrderPort {

    void save(Order order);
}
