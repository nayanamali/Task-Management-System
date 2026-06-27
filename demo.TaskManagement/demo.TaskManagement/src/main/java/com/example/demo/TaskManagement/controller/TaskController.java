package com.example.demo.TaskManagement.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.TaskManagement.entity.Task;
import com.example.demo.TaskManagement.service.TaskService;

@RestController
@RequestMapping("/Task")
public class TaskController {

	@Autowired
	public TaskService taskservice;
	
	@PostMapping("/create")
	public ResponseEntity<Task> createTask(@RequestBody Task task)
	{
		return ResponseEntity.ok(taskservice.createTask(task));
	}
	
	@GetMapping("/getall")
	public ResponseEntity<List<Task>> displayAllTask()
	{
		return ResponseEntity.ok(taskservice.displayAllTask());
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Optional<Task>> displayById(@PathVariable Integer id)
	{
		return ResponseEntity.ok(taskservice.displayById(id));
	}
	
	@PutMapping("/updateTask/{id}")
	public Task updateTask(@RequestBody Task task, @PathVariable Integer id)
	{
		return taskservice.updateTask(task, id);
	}
	
	@DeleteMapping("/deleteTask/{id}")
	public void deleteTask(@PathVariable Integer id)
	{
		 taskservice.deleteById(id);
	}
}
