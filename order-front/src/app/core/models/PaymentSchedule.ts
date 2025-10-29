import { Installment } from "./Installment";
import { PaymentMethod } from "./PaymentMethod";

export interface PaymentSchedule{
     generatedAt:Date;
     paymentMethod:PaymentMethod;
     installments:Installment[];
}