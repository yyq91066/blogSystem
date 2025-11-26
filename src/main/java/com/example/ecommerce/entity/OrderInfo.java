package com.example.ecommerce.entity;

import lombok.Data;

@Data
public class OrderInfo {
    private String id;
    private String ptname;
    private String school;
    private String name;
    private String user;
    private String kcname;
    private String addtime;
    private String courseStartTime;
    private String courseEndTime;
    private String examStartTime;
    private String examEndTime;
    private String status;
    private String process;
    private String remarks;
}