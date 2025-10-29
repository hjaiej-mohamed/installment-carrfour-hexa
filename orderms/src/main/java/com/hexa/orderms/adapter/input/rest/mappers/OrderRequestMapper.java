package com.hexa.orderms.adapter.input.rest.mappers;

import com.hexa.orderms.adapter.input.rest.dto.OrderRequest;
import com.hexa.orderms.domain.model.Order;
import org.springframework.stereotype.Component;

@Component
public class OrderRequestMapper {

    public Order orderRequestToDomain(OrderRequest orderRequest){
        return Order
                .builder()
                .totalAmount(orderRequest.getTotalAmount())
                .paymentMethod(orderRequest.getPaymentMethod())
                .build();
    }
}
