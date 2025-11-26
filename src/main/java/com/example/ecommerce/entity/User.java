package com.example.ecommerce.entity;

import lombok.Data;

@Data
public class User {
    private Long id;
    private String username;
    private String email;
    private String password;
    private String role; // USER, ADMIN
}