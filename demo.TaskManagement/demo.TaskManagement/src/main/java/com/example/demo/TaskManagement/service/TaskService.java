package com.example.demo.TaskManagement.service;

import java.util.List;
import java.util.Optional;

import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.demo.TaskManagement.Exception.TaskNotFound;
import com.example.demo.TaskManagement.entity.Task;
import com.example.demo.TaskManagement.repository.TaskRepository;

@Service
public class TaskService {
	
	@Autowired
	public TaskRepository TaskRepo;
	
	public Task createTask(Task task)
	{
		return TaskRepo.save(task);
	}
	
	public List<Task> displayAllTask()
	{
		return TaskRepo.findAll();
	}
	
	public Task updateTask(Task task,Integer id)
	{
		  Task task1 = TaskRepo.findById(id).orElseThrow(() -> new TaskNotFound("Task not found") );
		     
		     if(task1!=null)
		     {
		    	 task1.setTile(task.getTile());
		    	 task1.setDescription(task.getDescription());
		    	 task1.setAssignedTo(task.getAssignedTo());
		    	 task1.setPriority(task.getPriority());
		    	 task1.setStatus(task.getStatus());
		    	 task1.setEnddate(task.getEnddate());
		    	 
		    	 return TaskRepo.save(task1);
		     }
		     
		     return null;
		     
	}
	
	public void deleteById(Integer id) {

	    Task task = TaskRepo.findById(id)
	            .orElseThrow(() ->
	                    new TaskNotFound(
	                            "Product not found with id : " + id));

	    TaskRepo.delete(task);
	}

	public Optional<Task> displayById(Integer id) {

		  return TaskRepo.findById(id);
	}
}
