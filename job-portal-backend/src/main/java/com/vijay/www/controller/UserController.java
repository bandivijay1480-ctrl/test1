package com.vijay.www.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.vijay.www.entity.User;
import com.vijay.www.service.UserService;

@RestController
public class UserController {
	
	private UserService userService;
	public UserController(UserService userService) {
		this.userService=userService;
	}
	
	@PostMapping("/users")
	public ResponseEntity<?> saveUser(@RequestBody User user) {
		User savedUser = userService.saveUser(user);
		if(savedUser==null) {
			return ResponseEntity.status(HttpStatus.CONFLICT).body("Email Already Registered");
		}
		return ResponseEntity.status(HttpStatus.CREATED).body("User Created");
	}
	@GetMapping("/users")
	public List<User> getAllUsers(){
		return userService.getAllUsers();
	}
	@GetMapping("/users/{id}")
	public User getUserById(@PathVariable Long id) {
		return userService.getUserById(id);
	}
	@PutMapping("/users/{id}")
	public User updateUser(@PathVariable Long id,@RequestBody User user) {
		return userService.updateUser(id,user);
	}
	@DeleteMapping("/users/{id}")
	public String deleteUser(@PathVariable Long id) {
		return userService.deleteUser(id);
	}

}
