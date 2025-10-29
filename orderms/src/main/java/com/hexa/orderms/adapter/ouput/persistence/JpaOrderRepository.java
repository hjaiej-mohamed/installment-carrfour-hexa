package com.hexa.orderms.adapter.ouput.persistence;

import com.hexa.orderms.adapter.ouput.persistence.entities.OrderEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JpaOrderRepository extends JpaRepository<OrderEntity,Long> {
}
