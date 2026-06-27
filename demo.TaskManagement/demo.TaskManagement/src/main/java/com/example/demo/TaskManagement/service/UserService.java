package com.example.demo.TaskManagement.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.TaskManagement.entity.Task;
import com.example.demo.TaskManagement.entity.User;
import com.example.demo.TaskManagement.repository.UserRepository;


@Service
public class UserService {

	@Autowired
	private UserRepository userRepo;
	
	public User createUser(User user) {
		
		return userRepo.save(user);
	}

	public Optional<User> findUser(Integer id) {

	    return userRepo.findById(id);

	}
	

}
