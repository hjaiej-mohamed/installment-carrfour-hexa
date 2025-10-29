package com.hexa.orderms.adapter.ouput.persistence;

import com.hexa.orderms.adapter.ouput.persistence.entities.OrderEntity;
import com.hexa.orderms.domain.model.Order;
import org.springframework.stereotype.Component;
@Component
public class OrderMapper {
    public Order toDomain(OrderEntity order){
        return  Order.builder()
                .totalAmount(order.getTotalAmount())
                .build();
    }
    public OrderEntity toEntity(Order order){
        return  OrderEntity.builder()
                .totalAmount(order.getTotalAmount())
                .build();
    }
}
