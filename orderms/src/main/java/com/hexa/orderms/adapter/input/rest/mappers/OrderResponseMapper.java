package com.hexa.orderms.adapter.input.rest.mappers;


import com.hexa.orderms.adapter.input.rest.dto.OrderResponse;
import com.hexa.orderms.domain.model.PaymentSchedule;
import org.springframework.stereotype.Component;

@Component
public class OrderResponseMapper {
    public OrderResponse toOrderResponse(PaymentSchedule paymentSchedule){
        return  OrderResponse
                .builder()
                .paymentSchedule(paymentSchedule)
                .build();
    }
}
