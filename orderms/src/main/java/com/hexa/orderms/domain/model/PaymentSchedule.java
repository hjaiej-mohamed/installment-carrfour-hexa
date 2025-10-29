package com.hexa.orderms.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;


@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder

public class PaymentSchedule {
    private LocalDate generatedAt;
    PaymentMethod paymentMethod;
    List<Installment> installments;
}
