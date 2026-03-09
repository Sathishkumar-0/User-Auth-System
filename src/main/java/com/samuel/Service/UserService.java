package com.samuel.Service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.samuel.Entity.User;
import com.samuel.Repository.UserRepository;
import com.samuel.jwt.JwtUtil;

@Service
public class UserService {

	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private BCryptPasswordEncoder passwordEncoder;
	
	@Autowired
	private JwtUtil jwtUtil;
	
	public User registerUser(User user) {
		user.setPassword(passwordEncoder.encode(user.getPassword()));
		return userRepository.save(user);
	}
	
	public String loginUser(String username,String password) {
		Optional<User> optional = userRepository.findByUsername(username);
		if(optional.isEmpty()) {
			return "User not found";
		}
		User user = optional.get();
		if(passwordEncoder.matches(password, user.getPassword())) {
			return jwtUtil.generateToken(username);
		}else {
			return "Invalid password";
		}
		
	}
}
