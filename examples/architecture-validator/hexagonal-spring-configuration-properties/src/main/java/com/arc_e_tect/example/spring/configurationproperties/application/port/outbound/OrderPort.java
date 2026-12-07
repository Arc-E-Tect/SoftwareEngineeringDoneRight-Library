package com.arc_e_tect.example.spring.configurationproperties.application.port.outbound;

import com.arc_e_tect.example.spring.configurationproperties.application.domain.model.Order;

public interface OrderPort {

    void save(Order order);
}
