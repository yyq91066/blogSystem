package com.example.ecommerce.mapper;

import com.example.ecommerce.entity.Order;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface OrderMapper {
    
    @Select("SELECT * FROM orders WHERE id = #{id}")
    Order findById(Long id);
    
    @Select("SELECT * FROM orders WHERE user_id = #{userId}")
    List<Order> findByUserId(Long userId);
    
    @Select("SELECT * FROM orders")
    List<Order> findAll();
    
    @Insert("INSERT INTO orders(user_id, total_amount, status, created_at) VALUES(#{userId}, #{totalAmount}, #{status}, #{createdAt})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insert(Order order);
    
    @Update("UPDATE orders SET status=#{status} WHERE id=#{id}")
    void updateStatus(Order order);
}