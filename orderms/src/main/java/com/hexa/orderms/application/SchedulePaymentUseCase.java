package com.hexa.orderms.application;

import com.hexa.orderms.domain.model.Order;
import com.hexa.orderms.domain.model.PaymentSchedule;

public interface SchedulePaymentUseCase {
    public PaymentSchedule schedulePayment(Order order);
}
