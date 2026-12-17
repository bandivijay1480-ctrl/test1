package com.vijay.www.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.vijay.www.entity.User;
import com.vijay.www.repository.UserRepository;

@Service
public class UserService {
	private UserRepository userRepository;
	public UserService(UserRepository userRepository) {
		this.userRepository=userRepository;
	}
	
	public User saveUser(User user) {
		Optional<User> oldMail = userRepository.findByEmail(user.getEmail());
		if(oldMail.isPresent()) {
			return null;
		}
		return userRepository.save(user);
	}
	public List<User> getAllUsers(){
		return userRepository.findAll();
	}
	public User getUserById(Long id) {
		return userRepository.findById(id).orElse(null);
	}
	public User updateUser(Long id,User user) {
		User existingUser = userRepository.findById(id).orElse(null);
		if(existingUser!=null) {
		existingUser.setName(user.getName());
		existingUser.setPassword(user.getPassword());
		existingUser.setEmail(user.getEmail());
		existingUser.setRole(user.getRole());
		return userRepository.save(existingUser);
	}
	return null;
}
	public String deleteUser(Long id) {
		User oldUser = userRepository.findById(id).orElse(null);
		if(oldUser!=null) {
			userRepository.deleteById(id);
			return "user deleted successfully";
		}
		return "user not found";
		
		
	}

}
