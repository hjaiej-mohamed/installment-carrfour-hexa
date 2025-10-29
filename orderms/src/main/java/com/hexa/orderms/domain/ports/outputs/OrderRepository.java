package com.hexa.orderms.domain.ports.outputs;

import com.hexa.orderms.domain.model.Order;

public interface OrderRepository {
    public Order saveOrder(Order order);
}
