package com.hexa.orderms.application;

import com.hexa.orderms.domain.model.Order;

public interface PlaceOrderUseCase {
    public Order placeOrder(Order order);
}
