package com.salesSavvy.services;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.salesSavvy.entities.User;
import com.salesSavvy.repositories.UserRepository;

@Service
public class UserService {

	BCryptPasswordEncoder passwordEncoder;
	UserRepository userRepository;

	public UserService(UserRepository userRepository) {
		super();
		this.userRepository = userRepository;
		this.passwordEncoder = new BCryptPasswordEncoder();
	}
	
	public User userRegister(User user) {
		if (userRepository.findByUsername(user.getUsername()).isPresent()) {
			throw new RuntimeException("Username is already taken");
		}
		
		if (userRepository.findByEmail(user.getEmail()).isPresent()) {
			throw new RuntimeException("Email is already registered");
		}
		
		user.setPassword(passwordEncoder.encode(user.getPassword()));;
		
		return userRepository.save(user);
	}
	
}
