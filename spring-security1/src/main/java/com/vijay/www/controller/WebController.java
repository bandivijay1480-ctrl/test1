package com.vijay.www.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WebController {
     @GetMapping("/msg")
     public String home() {
    	 return "Welcome to spring security";
     }
}
