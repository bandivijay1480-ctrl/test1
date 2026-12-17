package com.vijay.www.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class WebController 
{
    @RequestMapping("/msg")
    public String home() {
    	return "index.html";
    }
}
