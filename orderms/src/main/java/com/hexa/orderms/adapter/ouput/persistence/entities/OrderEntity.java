package com.hexa.orderms.adapter.ouput.persistence.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="t_orders")
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class OrderEntity {
    @Id()
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    Double totalAmount;
}
