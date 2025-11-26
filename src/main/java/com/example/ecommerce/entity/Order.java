package com.example.ecommerce.entity;

import lombok.Data;

@Data
public class Order {
    private Long id;
    private Long userId;
    private Double totalAmount;
    private String status; // PENDING, CONFIRMED, SHIPPED, DELIVERED
    private Long createdAt;
}