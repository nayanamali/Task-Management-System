package com.example.demo.TaskManagement.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.TaskManagement.entity.Task;
import com.example.demo.TaskManagement.entity.User;


@Repository
public interface UserRepository extends JpaRepository<User,Integer> {
	User findByUsername(String username);


	User save(User user);

}