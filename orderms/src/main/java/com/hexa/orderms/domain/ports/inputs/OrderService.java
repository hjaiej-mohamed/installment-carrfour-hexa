package com.hexa.orderms.domain.ports.inputs;

import com.hexa.orderms.application.PlaceOrderUseCase;
import com.hexa.orderms.domain.model.Order;
import com.hexa.orderms.domain.ports.outputs.OrderRepository;

public class OrderService implements PlaceOrderUseCase {

    private OrderRepository orderRepository;
    public OrderService(OrderRepository orderRepository) {
        this.orderRepository =orderRepository;
    }

    @Override
    public Order placeOrder(Order order) {
        return orderRepository.saveOrder(order);
    }
}
