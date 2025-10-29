package com.hexa.orderms.configuration;

import com.hexa.orderms.domain.ports.inputs.OrderService;
import com.hexa.orderms.domain.ports.inputs.PaymentScheduleService;
import com.hexa.orderms.domain.ports.outputs.OrderRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OrderConfig {

    @Bean
    public OrderService orderService(OrderRepository orderRepository){
        return  new OrderService(orderRepository);
    }
    @Bean
    PaymentScheduleService paymentScheduleService(){
        return new PaymentScheduleService();
    }
}
