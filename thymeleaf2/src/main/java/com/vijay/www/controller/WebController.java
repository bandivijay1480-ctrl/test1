package com.vijay.www.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import com.vijay.www.model.User;





@Controller
public class WebController {
	
	@RequestMapping("/msg")
	public String home(Model model) {
		User u = new User(101,"vijay","bspl");
		model.addAttribute("user",u);
		return "index.html";
	}

}
