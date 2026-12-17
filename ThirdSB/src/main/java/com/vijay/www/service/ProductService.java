package com.vijay.www.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vijay.www.entity.Product;
import com.vijay.www.repository.ProductRepository;

@Service
public class ProductService {
    @Autowired
    private ProductRepository prodRepository;
    
    public String addProd(Product product) {
    	 prodRepository.save(product);
    	return "Record Inserted";
    }
}
