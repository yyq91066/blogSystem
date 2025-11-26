package com.example.ecommerce.mapper;

import com.example.ecommerce.entity.OrderInfo;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface OrderInfoMapper {
    
    @Select("SELECT * FROM order_info")
    List<OrderInfo> findAll();
    
    @Select("SELECT * FROM order_info WHERE id = #{id}")
    OrderInfo findById(String id);
    
    @Insert("INSERT INTO order_info(id, ptname, school, name, user, kcname, addtime, courseStartTime, courseEndTime, examStartTime, examEndTime, status, process, remarks) VALUES(#{id}, #{ptname}, #{school}, #{name}, #{user}, #{kcname}, #{addtime}, #{courseStartTime}, #{courseEndTime}, #{examStartTime}, #{examEndTime}, #{status}, #{process}, #{remarks})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insert(OrderInfo orderInfo);
    
    @Update("UPDATE order_info SET ptname=#{ptname}, school=#{school}, name=#{name}, user=#{user}, kcname=#{kcname}, addtime=#{addtime}, courseStartTime=#{courseStartTime}, courseEndTime=#{courseEndTime}, examStartTime=#{examStartTime}, examEndTime=#{examEndTime}, status=#{status}, process=#{process}, remarks=#{remarks} WHERE id=#{id}")
    void update(OrderInfo orderInfo);
    
    @Delete("DELETE FROM order_info WHERE id = #{id}")
    void deleteById(String id);
}