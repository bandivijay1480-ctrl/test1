package com.vijay.www.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WebController {
	 
       @Value("${spring.application.name}")
       private String name;
       @Value("${server.port}")
       private String port;
       
       @GetMapping("/msg")
       public String home() {
    	   return "Application Name :"+name+"|| Server Port :"+port;
       }
}
