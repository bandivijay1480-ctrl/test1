package com.vijay.www.service;

import java.time.LocalDate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.vijay.www.entity.Order;
import com.vijay.www.repository.OrderRepository;


@Service
public class OrderService {
	
	@Autowired
	private OrderRepository orderRepository;
    public Order firstOrder(String status) {
    	return orderRepository.findByStatus(status);
    }
    
    public Order secondOrder(String address) {
    	return orderRepository.findAddressBy(address);
    }
    
    public Order thirdOrder(LocalDate delivery) {
    	return orderRepository.findDeliveryBy(delivery);
    }
}
