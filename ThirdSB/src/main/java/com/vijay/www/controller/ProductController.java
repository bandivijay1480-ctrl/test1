package com.vijay.www.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.vijay.www.entity.Product;
import com.vijay.www.service.ProductService;

@Controller
public class ProductController {
	@RequestMapping("/msg")
	public String home() {
		return "index.jsp";
	}
	@Autowired
	private ProductService prodService;
	
	@RequestMapping("/addProd")
	@ResponseBody
	public String addProd(Product product) {
		
		return prodService.addProd(product);
		
	}

}
