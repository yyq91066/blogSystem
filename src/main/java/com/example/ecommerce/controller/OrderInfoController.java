package com.example.ecommerce.controller;

import com.example.ecommerce.entity.OrderInfo;
import com.example.ecommerce.service.OrderInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/order-info")
@CrossOrigin
public class OrderInfoController {
    
    @Autowired
    private OrderInfoService orderInfoService;
    
    @GetMapping("/{oid}")
    public Object getOrderInfo(@PathVariable String oid) {
        // 这里需要调用外部API获取数据
        // 由于我们无法直接访问外部系统，这里返回一个模拟的响应
        return null;
        //return new ResponseData(1, List.of(new OrderInfo("1914951", "奶昔-知道/智慧树（慢）", "自动识别", "", "15966943390", "中国共产党历史", "2025-11-05 18:56:48", "", "", "2025-12-22 00:00:00", "2025-12-22 23:59:59", "平时分", "30%", "进度:30/100 考试详情:等待开考 习惯详情:4/20 互动分详情:9/10 见面课详情:0.0 剩余学习天数:15 无掌握度要求 | 考试状态：等待开考 | 更新时间：Sun, 09 Nov 2025 09:14:13 GMT")));
    }
}

class ResponseData {
    private int code;
    private List<OrderInfo> data;
    
    public ResponseData(int code, List<OrderInfo> data) {
        this.code = code;
        this.data = data;
    }
    
    // getter和setter方法
    public int getCode() {
        return code;
    }
    
    public void setCode(int code) {
        this.code = code;
    }
    
    public List<OrderInfo> getData() {
        return data;
    }
    
    public void setData(List<OrderInfo> data) {
        this.data = data;
    }
}