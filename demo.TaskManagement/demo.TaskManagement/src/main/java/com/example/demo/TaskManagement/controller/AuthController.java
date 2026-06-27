package com.example.demo.TaskManagement.controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.TaskManagement.controller.Login.LoginRequest;
import com.example.demo.TaskManagement.controller.Login.LoginResponse;
import com.example.demo.TaskManagement.entity.User;
import com.example.demo.TaskManagement.repository.UserRepository;
import com.example.demo.TaskManagement.security.JwtUtil;



@RestController
@RequestMapping("/auth")
public class AuthController {

	@Autowired
	public JwtUtil jwtutility;
	
	@Autowired
	public AuthenticationManager authmanager;
	
	@Autowired
	public UserRepository UserRepo;
	
	@Autowired
	private PasswordEncoder passwordEncoder;
	
	@PostMapping("/register")
	public User createUser(@RequestBody User user)
	{
		user.setPassword(passwordEncoder.encode(user.getPassword()));
		return UserRepo.save(user);
	}
	
	@PostMapping("/login")
	public LoginResponse login(@RequestBody LoginRequest login)
	{
		authmanager.authenticate(new UsernamePasswordAuthenticationToken(
				  
				login.getUsername(),
				login.getPassword()
				
				)
			);
	
	
	String token=jwtutility.generateToken(login.getUsername());
	
	return new LoginResponse(token);
   }
}
