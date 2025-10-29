package com.hexa.orderms.adapter.input.rest;

import com.hexa.orderms.adapter.input.rest.dto.OrderRequest;
import com.hexa.orderms.adapter.input.rest.dto.OrderResponse;
import com.hexa.orderms.adapter.input.rest.mappers.OrderRequestMapper;
import com.hexa.orderms.adapter.input.rest.mappers.OrderResponseMapper;
import com.hexa.orderms.domain.model.Order;
import com.hexa.orderms.domain.model.PaymentSchedule;
import com.hexa.orderms.domain.ports.inputs.OrderService;
import com.hexa.orderms.domain.ports.inputs.PaymentScheduleService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/orders/")
@RequiredArgsConstructor
@Slf4j
@CrossOrigin("*")
public class OrderController {

    private final OrderService orderService;
    private final OrderRequestMapper orderRequestMapper;
    private final OrderResponseMapper orderResponseMapper;
    private final PaymentScheduleService paymentScheduleService;

    @PostMapping()
    public ResponseEntity<OrderResponse> placeOrder(@RequestBody @Valid OrderRequest orderRequest){
        log.info("Order: {}",orderRequest.toString());
        Order order = orderService.placeOrder(orderRequestMapper.orderRequestToDomain(orderRequest));
        log.info("Order: {}",order.toString());
        PaymentSchedule  paymentSchedule = paymentScheduleService.schedulePayment(order);
        return ResponseEntity
                .ok(
                        orderResponseMapper
                                .toOrderResponse(paymentSchedule
                                )
                );
    }

}
