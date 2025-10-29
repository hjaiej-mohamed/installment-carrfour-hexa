package com.hexa.orderms.domain.ports.inputs;

import com.hexa.orderms.application.SchedulePaymentUseCase;
import com.hexa.orderms.domain.model.Installment;
import com.hexa.orderms.domain.model.Order;
import com.hexa.orderms.domain.model.PaymentSchedule;

import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;
import java.util.List;

public class PaymentScheduleService implements SchedulePaymentUseCase  {
    @Override
    public PaymentSchedule schedulePayment(Order order) {
        Period period = null;
        PaymentSchedule paymentSchedule = PaymentSchedule
                .builder()
                .paymentMethod(order.getPaymentMethod())
                .generatedAt(LocalDate.now())
                .build();
        List<Installment> installments = new ArrayList<>();
        switch (order.getPaymentMethod()){
            case TRANSFER_BANK:
                installments = getInstallments(0, order.getTotalAmount());
                paymentSchedule.setInstallments(installments);
                return paymentSchedule;
            case THREE_INSTALLMENTS:
                 installments = getInstallments(3, order.getTotalAmount());
                paymentSchedule.setInstallments(installments);
                return paymentSchedule;
            case FOUR_INSTALLMENTS:
                installments = getInstallments(4, order.getTotalAmount());
                paymentSchedule.setInstallments(installments);
                return paymentSchedule;
            default:
                throw new IllegalArgumentException("Payment method is invalid");
        }
    }


    private Period getPeriod(Integer nbInstallments){
        switch (nbInstallments){
            case 0:
                return Period.ZERO;
            case 3:
                return Period.of(0,4,0);
            case 4:
                return Period.of(0,3,0);
            default:
                throw new IllegalArgumentException("Number of installments is invalid");
        }
    }
    private Double getFees(Integer nbInstallments,Double installmentAmount){
        Double fees = null;
        switch (nbInstallments){
            case 0:
                fees =1d;
                return fees;
            case 3:
                fees = 0d;
                return fees;
            case 4:
                fees = (Double) installmentAmount * 0.05;
                return fees;
            default:
                throw  new IllegalArgumentException("Number of installments is invalid");
        }
    }
    public List<Installment> getInstallments(Integer nbInstallments,Double totalAmount){
        List<Installment> installments = new ArrayList<>();
        if(nbInstallments!=0) {
            Double installmentAmount = (Double) totalAmount / nbInstallments;
            Period period = getPeriod(nbInstallments);
            Double fees = getFees(nbInstallments, installmentAmount);
            for (int i = 0; i < nbInstallments; i++) {
                Installment installment = Installment
                        .builder()
                        .amount(installmentAmount)
                        .date(LocalDate.now().plusMonths((long)i * period.getMonths()))
                        .fees(fees)
                        .build();
                installments.add(installment);
            }
        }
        return installments;
    }
}
