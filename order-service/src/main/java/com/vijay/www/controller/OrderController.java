package com.vijay.www.controller;import java.time.LocalDate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.vijay.www.entity.Order;
import com.vijay.www.service.OrderService;

@RequestMapping("/order")
@RestController
public class OrderController {
	
	@Autowired
	private OrderService orderService;
	@GetMapping("/first/{status}")
	public Order firstOrder(@PathVariable String status) {
		return orderService.firstOrder(status);
	}
	@GetMapping("/second/{address}")
	public Order secondOrder(@PathVariable String address) {
		return orderService.secondOrder(address);
	}
	
	@GetMapping("/third/{delivery}")
	public Order thirdOrder(@PathVariable LocalDate delivery) {
		return orderService.thirdOrder(delivery);
	}

}
