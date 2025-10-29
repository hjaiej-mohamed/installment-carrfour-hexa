package com.hexa.orderms.adapter.input.rest.dto;

import com.hexa.orderms.domain.model.PaymentSchedule;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class OrderResponse {
    private PaymentSchedule paymentSchedule;
}
