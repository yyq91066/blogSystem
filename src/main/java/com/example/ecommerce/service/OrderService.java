package com.example.ecommerce.service;

import com.example.ecommerce.entity.Order;
import com.example.ecommerce.entity.OrderItem;
import com.example.ecommerce.mapper.OrderItemMapper;
import com.example.ecommerce.mapper.OrderMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {
    
    @Autowired
    private OrderMapper orderMapper;
    
    @Autowired
    private OrderItemMapper orderItemMapper;
    
    public Order findById(Long id) {
        return orderMapper.findById(id);
    }
    
    public List<Order> findByUserId(Long userId) {
        return orderMapper.findByUserId(userId);
    }
    
    public List<Order> findAll() {
        return orderMapper.findAll();
    }
    
    public void save(Order order) {
        if (order.getId() == null) {
            orderMapper.insert(order);
        } else {
            orderMapper.updateStatus(order);
        }
    }
    
    public List<OrderItem> findOrderItemsByOrderId(Long orderId) {
        return orderItemMapper.findByOrderId(orderId);
    }
    
    public void addOrderItem(OrderItem orderItem) {
        orderItemMapper.insert(orderItem);
    }
}