package com.vijay.www.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vijay.www.dto.UserRequest;
import com.vijay.www.entity.User;
import com.vijay.www.repository.UserRepository;

@Service
public class UserService {
     
	@Autowired
	private UserRepository userRepository;
	
	public User saveUser(UserRequest userRequest) {
		User user =
				User.build(null, userRequest.getName(), userRequest.getEmail(), 
						userRequest.getPhone(), userRequest.getAge(), userRequest.getGender(),
						userRequest.getNationality());
		return userRepository.save(user);
	}
}
