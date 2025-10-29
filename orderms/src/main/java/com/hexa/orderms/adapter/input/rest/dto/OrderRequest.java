package com.hexa.orderms.adapter.input.rest.dto;

import com.hexa.orderms.domain.model.PaymentMethod;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class OrderRequest {
    private Double totalAmount;
    private PaymentMethod paymentMethod;
}
