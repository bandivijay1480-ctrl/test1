package com.vijay.www.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WebController {
	
	@GetMapping("/public")
	public String publicHandler() {
		return "public endpoint";
	}
	
	@GetMapping("/user")
	public String userHandler() {
		return "public end point";
	}

	@GetMapping("/admin")
	public String adminHandler() {
		return "admin endpoint";
	}
}
