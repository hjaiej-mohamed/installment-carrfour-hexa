package com.hexa.orderms.adapter.ouput.persistence;

import com.hexa.orderms.domain.model.Order;
import com.hexa.orderms.domain.ports.outputs.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class JpaOrderRepositoryAdapter implements OrderRepository {

    private final JpaOrderRepository jpaOrderRepository;
    private final OrderMapper orderMapper;
    @Override
    public Order saveOrder(Order order) {
        //return orderMapper.toDomain(jpaOrderRepository.save(orderMapper.toEntity(order)));
        return order;
    }
}
