package com.example.ecommerce.service;

import com.example.ecommerce.entity.Product;
import com.example.ecommerce.mapper.ProductMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    
    @Autowired
    private ProductMapper productMapper;
    
    public List<Product> findAll() {
        return productMapper.findAll();
    }
    
    public Product findById(Long id) {
        return productMapper.findById(id);
    }
    
    public void save(Product product) {
        if (product.getId() == null) {
            productMapper.insert(product);
        } else {
            productMapper.update(product);
        }
    }
    
    public void deleteById(Long id) {
        productMapper.deleteById(id);
    }
}