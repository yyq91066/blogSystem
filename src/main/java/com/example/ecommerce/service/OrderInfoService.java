package com.example.ecommerce.service;

import com.example.ecommerce.entity.OrderInfo;
import com.example.ecommerce.mapper.OrderInfoMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderInfoService {
    
    @Autowired
    private OrderInfoMapper orderInfoMapper;
    
    public List<OrderInfo> findAll() {
        return orderInfoMapper.findAll();
    }
    
    public OrderInfo findById(String id) {
        return orderInfoMapper.findById(id);
    }
    
    public void save(OrderInfo orderInfo) {
        if (orderInfo.getId() == null) {
            orderInfoMapper.insert(orderInfo);
        } else {
            orderInfoMapper.update(orderInfo);
        }
    }
    
    public void deleteById(String id) {
        orderInfoMapper.deleteById(id);
    }
}