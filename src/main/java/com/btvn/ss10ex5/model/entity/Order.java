package com.btvn.ss10ex5.model.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "store_orders")
@Data
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String orderCode;
    private Double totalAmount;
    private String status; // PENDING, SUCCESS, FAILED
}