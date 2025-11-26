package com.example.ecommerce.mapper;

import com.example.ecommerce.entity.Product;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface ProductMapper {
    
    @Select("SELECT * FROM products")
    List<Product> findAll();
    
    @Select("SELECT * FROM products WHERE id = #{id}")
    Product findById(Long id);
    
    @Insert("INSERT INTO products(name, description, price, stock, category) VALUES(#{name}, #{description}, #{price}, #{stock}, #{category})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insert(Product product);
    
    @Update("UPDATE products SET name=#{name}, description=#{description}, price=#{price}, stock=#{stock}, category=#{category} WHERE id=#{id}")
    void update(Product product);
    
    @Delete("DELETE FROM products WHERE id = #{id}")
    void deleteById(Long id);
}